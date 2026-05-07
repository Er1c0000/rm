package top.rangming.nrv.module.nrv.executor.service.ops;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import top.rangming.nrv.framework.tenant.core.context.TenantContextHolder;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverInfoDetailRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo.DetailBaseVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.company.AdlCompanyDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;
import top.rangming.nrv.module.nrv.admin.service.adl.company.AdlCompanyService;
import top.rangming.nrv.module.nrv.admin.service.adl.driver.AdlDriverService;
import top.rangming.nrv.module.nrv.admin.service.adl.vehicle.AdlVehicleService;
import top.rangming.nrv.module.nrv.admin.service.contrast.*;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;
import top.rangming.nrv.module.nrv.admin.service.info.DriverInfoService;
import top.rangming.nrv.module.nrv.admin.service.info.VehicleInfoService;
import top.rangming.nrv.module.nrv.admin.service.operate.OperateDepartService;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
@Slf4j
public class CoiContrastJob {

    @Resource
    private OperateDepartService operateDepartService;
    @Resource
    private AdlDriverService adlDriverService;
    @Resource
    private AdlVehicleService adlVehicleService;
    @Resource
    private AdlCompanyService adlCompanyService;

    @Resource
    private DriverInfoService driverInfoService;
    @Resource
    private VehicleInfoService vehicleInfoService;
    @Resource
    private CompanyInfoService companyInfoService;
    @Resource
    private DriverCompareResultService driverCompareResultService;
    @Resource
    private VehicleCompareResultService vehicleCompareResultService;
    @Resource
    private CompanyCompareResultService companyCompareResultService;
    @Resource
    private DriverCompareLicenseService driverCompareLicenseService;
    @Resource
    private VehicleCompareNoService vehicleCompareNoService;
    @Resource
    private CompanyCompareUsccService companyCompareUsccService;

    @Resource
    private ObjectMapper objectMapper;

    @XxlJob("coiCompareHandler")
    public void coiContrastHandler() throws JsonProcessingException {
        TenantContextHolder.setTenantId(171L);
        // 当前时间
        LocalDateTime endTime = LocalDateTime.now();
        // 往前推 8 小时
        LocalDateTime startTime = endTime.minusMinutes(1440);
        List<OperateDepartDO> operateDepartDOList = operateDepartService.getListByInsertTime(startTime, endTime);
        for (OperateDepartDO operateDepartDO : operateDepartDOList) {
            String companyId = operateDepartDO.getCompanyId();
            String licenseId = operateDepartDO.getLicenseId();
            String vehicleNo = operateDepartDO.getVehicleNo();

            // ====== 驾驶员比对 ======
            DriverInfoDetailRespVO driverInfo = driverInfoService.getDriverDetail(companyId, licenseId);
            AdlDriverDO adlDriverDO = adlDriverService.getAdlDriverByLicenseNo(licenseId);

            DriverCompareResultSaveReqVO resultDO = DriverCompareResultSaveReqVO.builder()
                    .departId(operateDepartDO.getId())
                    .licenseNo(licenseId)
                    .orderId(operateDepartDO.getOrderId())
                    .area(operateDepartDO.getAddress())
                    .build();

            if (driverInfo != null && adlDriverDO != null) {
                Map<String, DiffResult> compare = compare(adlDriverDO, driverInfo);
                if (compare.isEmpty()) {
                    // 数据一致
                    resultDO.setResultCode(0);
                    resultDO.setDiffDetail(null);
                } else {
                    // 存在差异
                    resultDO.setResultCode(1);
                    resultDO.setDiffDetail(objectMapper.writeValueAsString(compare));
                }
            } else if (adlDriverDO == null) {
                // ADL 数据缺失
                resultDO.setResultCode(2);
                resultDO.setDiffDetail(null);
            } else {
                // driverInfo 数据缺失
                resultDO.setResultCode(1);
                Map<String, DiffResult> diffMap = new HashMap<>();
                diffMap.put("driverInfoMissing", new DiffResult(adlDriverDO, null));
                resultDO.setDiffDetail(objectMapper.writeValueAsString(diffMap));
            }
            // 保存比对结果
            driverCompareResultService.createOrUpdateResult(resultDO);

            if (driverInfo != null) {
                DriverCompareLicenseSaveReqVO licenseRecord = new DriverCompareLicenseSaveReqVO();
                licenseRecord.setLicenseNo(licenseId);  // 驾驶证号
                licenseRecord.setDriverName(driverInfo.getDriverName());  // 驾驶员姓名
                licenseRecord.setResultCode(resultDO.getResultCode());  // 使用之前获取的result_code
                if (adlDriverDO != null) {
                    licenseRecord.setHasQualification(adlDriverDO.getQualificationNo() != null);
                } else {
                    licenseRecord.setHasQualification(false);
                }

                // 保存驾驶证比对记录
                driverCompareLicenseService.createOrUpdateRecord(licenseRecord);
            }

            // ====== 车辆比对 ======
            DetailBaseVO vehicleInfo = vehicleInfoService.getDB(companyId, vehicleNo);
            AdlVehicleDO adlVehicleDO = adlVehicleService.getAdlVehicleByPlateNo(vehicleNo);

            VehicleCompareResultSaveReqVO vehicleResult = VehicleCompareResultSaveReqVO.builder()
                    .departId(operateDepartDO.getId())
                    .vehicleNo(vehicleNo)
                    .orderId(operateDepartDO.getOrderId())
                    .area(operateDepartDO.getAddress())
                    .build();

            if (vehicleInfo != null && adlVehicleDO != null) {
                Map<String, DiffResult> compare = compareVehicle(adlVehicleDO, vehicleInfo);
                if (compare.isEmpty()) {
                    vehicleResult.setResultCode(0);
                    vehicleResult.setDiffDetail(null);
                } else {
                    vehicleResult.setResultCode(1);
                    vehicleResult.setDiffDetail(objectMapper.writeValueAsString(compare));
                }
            } else if (adlVehicleDO == null) {
                vehicleResult.setResultCode(2);
                vehicleResult.setDiffDetail(null);
            } else {
                vehicleResult.setResultCode(1);
                Map<String, DiffResult> diffMap = new HashMap<>();
                diffMap.put("vehicleInfoMissing", new DiffResult(adlVehicleDO, null));
                vehicleResult.setDiffDetail(objectMapper.writeValueAsString(diffMap));
            }
            vehicleCompareResultService.createOrUpdateResult(vehicleResult);

            if (vehicleInfo != null) {
                VehicleCompareNoSaveReqVO vehicleRecord = new VehicleCompareNoSaveReqVO();
                vehicleRecord.setVehicleNo(vehicleNo);  // 车辆号牌
                vehicleRecord.setResultCode(vehicleResult.getResultCode());  // 使用之前获取的result_code
                if (adlVehicleDO != null) {
                    vehicleRecord.setHasQualification(adlVehicleDO.getTransportCertNo() != null);
                } else {
                    vehicleRecord.setHasQualification(false);
                }
                // 保存车辆运输证比对记录
                vehicleCompareNoService.createOrUpdateRecord(vehicleRecord);
            }

            // ====== 企业比对 ======
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
            String companyName = companyInfo != null ? companyInfo.getCompanyName() : " ";
            AdlCompanyDO adlCompanyDO = adlCompanyService.getAdlCompanyByCompanyName(companyName);

            CompanyCompareResultSaveReqVO companyResult = CompanyCompareResultSaveReqVO.builder()
                    .departId(operateDepartDO.getId())
                    .companyId(companyId)
                    .orderId(operateDepartDO.getOrderId())
                    .area(operateDepartDO.getAddress())
                    .build();

            if (companyInfo != null && adlCompanyDO != null) {
                Map<String, DiffResult> compare = compareCompany(adlCompanyDO, companyInfo);
                if (compare.isEmpty()) {
                    companyResult.setResultCode(0);
                    companyResult.setDiffDetail(null);
                } else {
                    companyResult.setResultCode(1);
                    companyResult.setDiffDetail(objectMapper.writeValueAsString(compare));
                }
            } else if (adlCompanyDO == null) {
                companyResult.setResultCode(2);
                companyResult.setDiffDetail(null);
            } else {
                companyResult.setResultCode(1);
                Map<String, DiffResult> diffMap = new HashMap<>();
                diffMap.put("companyInfoMissing", new DiffResult(adlCompanyDO, null));
                companyResult.setDiffDetail(objectMapper.writeValueAsString(diffMap));
            }
            companyCompareResultService.createOrUpdateResult(companyResult);

            if (companyInfo != null) {
                CompanyCompareUsccSaveReqVO usccRecord = new CompanyCompareUsccSaveReqVO();
                usccRecord.setResultCode(companyResult.getResultCode());
                usccRecord.setCompanyName(companyInfo.getCompanyName());
                usccRecord.setCompanyId(companyId);
                if (adlCompanyDO != null) {
                    usccRecord.setUscc(adlCompanyDO.getUscc());
                }else{
                    usccRecord.setUscc(companyInfo.getIdentifier());
                }
                companyCompareUsccService.createOrUpdateRecord(usccRecord);
            }
        }
    }

    private LocalDate toLocalDate(Long millis) {
        if (millis == null) return null;
        DateTimeFormatter yyyyMMdd = DateTimeFormatter.ofPattern("yyyyMMdd");
        try {
            return LocalDate.parse(millis.toString(), yyyyMMdd);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return null;
        }
    }

    public Map<String, DiffResult> compare(AdlDriverDO a, DriverInfoDetailRespVO b) {
        Map<String, DiffResult> result = new HashMap<>();

        putIfDiff(result, "驾驶员姓名", a.getName(), b.getDriverName());
        putIfDiff(result, "驾驶员手机号", a.getPhone(), b.getDriverPhone());
        putIfDiff(result, "驾驶员地区", a.getRegionCode(), b.getAddress());
        putIfDiff(result, "驾驶员国籍", a.getNationality(), b.getDriverNationality());
        putIfDiff(result, "驾驶员民族", a.getEthnicity(), b.getDriverNation());
        putIfDiff(result, "驾驶员婚姻状态", a.getMaritalStatus(), b.getDriverMaritalStatus());
        putIfDiff(result, "驾驶员外语能力", a.getLanguageSkill(), b.getDriverLanguageLevel());
        putIfDiff(result, "驾驶员教育水平", a.getEducation(), b.getDriverEducation());
        putIfDiff(result, "驾驶员地址", a.getAddress(), b.getDriverContactAddress());
        putIfDiff(result, "公司名称", a.getCompanyName(), b.getCompanyName());
        putIfDiff(result, "驾驶证类别", a.getLicenseClass(), b.getDriverType());

        // 日期字段（转 LocalDate）
        putIfDiff(result, "驾驶证初领日期",
                a.getFirstLicenseDate(), toLocalDate(b.getGetDriverLicenseDate()));
        putIfDiff(result, "驾驶证有效期始",
                a.getLicenseValidFrom(), toLocalDate(b.getDriverLicenseOn()));
        putIfDiff(result, "驾驶证有效期止",
                a.getLicenseValidTo(), toLocalDate(b.getDriverLicenseOff()));

        putIfDiff(result, "从业资格证号", a.getQualificationNo(), b.getCertificateNo());
        putIfDiff(result, "网络预约出租汽车驾驶员证发证机构", a.getOnlineTaxiCertOrg(), b.getNetworkCarIssueOrganization());
        putIfDiff(result, "资格证发证日期", a.getQualificationIssueDate(), toLocalDate(b.getNetworkCarIssueDate()));
        putIfDiff(result, "初次领取资格证日期", a.getFirstQualificationDate(), toLocalDate(b.getGetNetworkCarProofDate()));
        putIfDiff(result, "资格证有效起始日期", a.getQualificationValidFrom(), toLocalDate(b.getNetworkCarProofOn()));
        putIfDiff(result, "资格证有效截止日期", a.getQualificationValidTo(), toLocalDate(b.getNetworkCarProofOff()));
        putIfDiff(result, "是否专职驾驶员", a.getIsFulltime(), b.getFullTimeDriver());
        putIfDiff(result, "紧急情况联系人", a.getEmergencyContact(), b.getEmergencyContact());
        putIfDiff(result, "紧急情况联系人电话", a.getEmergencyContactPhone(), b.getEmergencyContactPhone());
        putIfDiff(result, "合同(或协议)有效期起", a.getContractValidFrom(), toLocalDate(b.getContractOn()));
        putIfDiff(result, "合同(或协议)有效期止", a.getContractValidTo(), toLocalDate(b.getContractOff()));
        return result;
    }

    public Map<String, DiffResult> compareVehicle(AdlVehicleDO a, DetailBaseVO b) {
        Map<String, DiffResult> result = new HashMap<>();
        // 基本信息对比
        putIfDiff(result, "车牌号", a.getPlateNo(), b.getVehicleNo());
        putIfDiff(result, "车牌颜色", a.getPlateColor(), b.getPlateColor());
        putIfDiff(result, "公司名称", a.getCompanyName(), b.getCompanyName());
        putIfDiff(result, "绑定驾驶员姓名", a.getDriverName(), b.getOwnerName());
        putIfDiff(result, "车辆品牌", a.getBrand(), b.getBrand());
        putIfDiff(result, "车辆型号", a.getModel(), b.getModel());
        putIfDiff(result, "燃料类型", a.getFuelType(), b.getFuelType());
        putIfDiff(result, "运输证字号", a.getTransportCertNo(), b.getCertificate());
        putIfDiff(result, "车辆运输证发证机构", a.getTransportCertOrg(), b.getTransAgency());
        putIfDiff(result, "注册地行政区划代码", a.getRegionCode(), b.getAddress());
        putIfDiff(result, "车辆所有人", a.getOwner(), b.getOwnerName());
        putIfDiff(result, "车身颜色", a.getBodyColor(), b.getVehicleColor());
        putIfDiff(result, "发动机号", a.getEngineNo(), b.getEngineId());
        putIfDiff(result, "车辆VIN码", a.getVin(), b.getVin());
        putIfDiff(result, "核定载客数", a.getSeats(), b.getSeats());

        // 日期字段对比
        putIfDiff(result, "初次发证日期", a.getFirstIssueDate(), toLocalDate(b.getCertifyDateB()));
        putIfDiff(result, "有效起始日期", a.getValidFrom(), toLocalDate(b.getTransDateStart()));
        putIfDiff(result, "有效截止日期", a.getValidTo(), toLocalDate(b.getTransDateStop()));
        putIfDiff(result, "车辆注册日期", a.getRegisterDate(), toLocalDate(b.getCertifyDateA()));
        putIfDiff(result, "车辆下次年检时间", a.getNextAnnualInspect(), toLocalDate(b.getNextFixDate()));
        putIfDiff(result, "车辆年度审验状态", a.getAnnualStatus(), b.getCheckState());

        // GPS 信息对比
        putIfDiff(result, "卫星定位装置品牌", a.getGpsBrand(), b.getGpsBrand());
        putIfDiff(result, "卫星定位装置型号", a.getGpsModel(), b.getGpsModel());
        putIfDiff(result, "卫星定位装置IMEI码", a.getGpsImei(), b.getGpsImei());
        putIfDiff(result, "卫星定位装置安装时间", a.getGpsInstallTime(), toLocalDate(b.getGpsInstallDate()));

        return result;
    }

    public Map<String, DiffResult> compareCompany(AdlCompanyDO a, CompanyInfoDO b) {
        Map<String, DiffResult> result = new HashMap<>();
        putIfDiff(result, "公司名称", a.getName(), b.getCompanyName());
        putIfDiff(result, "公司简称", a.getShortName(), b.getCompanyNameAlias());
        putIfDiff(result, "法人代表姓名", a.getLegalName(), b.getLegalName());
        putIfDiff(result, "法人代表身份证号", a.getLegalIdcard(), b.getLegalId());
        putIfDiff(result, "法人代表电话", a.getLegalPhone(), b.getLegalPhone());
        putIfDiff(result, "统一社会信用代码", a.getUscc(), b.getIdentifier());
        putIfDiff(result, "注册地行政区划代码", a.getRegionCode(), b.getAddress());
        putIfDiff(result, "详细地址", a.getAddress(), b.getContactAddress());
        putIfDiff(result, "注册资本（元）", a.getRegCapital(), b.getRegCapital());

        return result;
    }

    private void putIfDiff(Map<String, DiffResult> map, String fieldName,
                           Object adlValue, Object respValue) {
        if (!Objects.equals(adlValue, respValue)) {
            map.put(fieldName, new DiffResult(adlValue, respValue));
        }
    }
}

@Data
@AllArgsConstructor
class DiffResult {
    private final Object adlValue;   // AdlDriverDO 的值
    private final Object baseValue;  // DriverInfoDetailRespVO 的
}
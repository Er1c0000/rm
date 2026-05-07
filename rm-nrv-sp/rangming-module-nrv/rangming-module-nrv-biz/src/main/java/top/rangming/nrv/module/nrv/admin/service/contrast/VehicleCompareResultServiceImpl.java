package top.rangming.nrv.module.nrv.admin.service.contrast;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import top.rangming.nrv.framework.ip.core.utils.AreaUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverInfoDetailRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayRespVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareResultDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareResultDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;

import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCreateDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.VehicleCompareResultMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.operate.OperateDepartMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.operate.OperatePayMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.order.OrderMapper;
import top.rangming.nrv.module.nrv.admin.service.adl.driver.AdlDriverService;
import top.rangming.nrv.module.nrv.admin.service.adl.vehicle.AdlVehicleService;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;
import top.rangming.nrv.module.nrv.admin.service.info.DriverInfoService;

import static top.rangming.nrv.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.nrv.module.nrv.enums.ErrorCodeConstants.*;

/**
 * 车辆信息比对结果 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class VehicleCompareResultServiceImpl implements VehicleCompareResultService {

    @Resource
    private VehicleCompareResultMapper vehicleCompareResultMapper;
    @Resource
    private OperateDepartMapper operateDepartMapper;
    @Resource
    private OperatePayMapper operatePayMapper;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private CompanyInfoService companyInfoService;
    @Resource
    private DriverInfoService driverInfoService;
    @Resource
    private AdlDriverService adlDriverService;
    @Resource
    private AdlVehicleService adlVehicleService;

    @Override
    public Long createVehicleCompareResult(VehicleCompareResultSaveReqVO createReqVO) {
        // 插入
        VehicleCompareResultDO vehicleCompareResult = BeanUtils.toBean(createReqVO, VehicleCompareResultDO.class);
        vehicleCompareResultMapper.insert(vehicleCompareResult);
        // 返回
        return vehicleCompareResult.getId();
    }

    @Override
    public void updateVehicleCompareResult(VehicleCompareResultSaveReqVO updateReqVO) {
        // 校验存在
        validateVehicleCompareResultExists(updateReqVO.getId());
        // 更新
        VehicleCompareResultDO updateObj = BeanUtils.toBean(updateReqVO, VehicleCompareResultDO.class);
        vehicleCompareResultMapper.updateById(updateObj);
    }

    @Override
    public void deleteVehicleCompareResult(Long id) {
        // 校验存在
        validateVehicleCompareResultExists(id);
        // 删除
        vehicleCompareResultMapper.deleteById(id);
    }

    private void validateVehicleCompareResultExists(Long id) {
        if (vehicleCompareResultMapper.selectById(id) == null) {
            throw exception(VEHICLE_COMPARE_RESULT_NOT_EXISTS);
        }
    }

    @Override
    public VehicleCompareResultDO getVehicleCompareResult(Long id) throws JsonProcessingException {
        VehicleCompareResultDO vehicleCompareResultDO = vehicleCompareResultMapper.selectById(id);
        if (vehicleCompareResultDO.getResultCode() == 1) {
            dataConvert(vehicleCompareResultDO);
        }
        return vehicleCompareResultDO;
    }

    @Override
    public PageResult<VehicleCompareResultDO> getVehicleCompareResultPage(VehicleCompareResultPageReqVO pageReqVO) {
        return vehicleCompareResultMapper.selectPage(pageReqVO);
    }

    @Override
    public List<VehicleCompareResultDO> listAdlMissing() {
        return vehicleCompareResultMapper.selectList(
                new LambdaQueryWrapper<VehicleCompareResultDO>()
                        .ne(VehicleCompareResultDO::getResultCode, 2)
                        .eq(VehicleCompareResultDO::getDeleted, false)
                        .last("LIMIT 50")
        );
    }


    @Override
    public List<Map<String, Object>> groupByAreaCount() {
        // 直接使用UTC+8时区的今天日期范围
        ZoneId beijingZone = ZoneId.of("Asia/Shanghai");

        // 获取北京时区的今天开始和结束时间
        LocalDateTime todayStartBeijing = LocalDate.now(beijingZone).atStartOfDay();
        LocalDateTime todayEndBeijing = todayStartBeijing.plusDays(1).minusNanos(1);

        List<Map<String, Object>> resultList = vehicleCompareResultMapper.selectMaps(
                new QueryWrapper<VehicleCompareResultDO>()
                        .eq("result_code", 2)
                        .select("area", "COUNT(*) as count")
                        .isNotNull("area")
                        .between("update_time", todayStartBeijing, todayEndBeijing)
                        .groupBy("area")
                        .orderByDesc("count") // 按数量降序
        );
        for (Map<String, Object> resultMap : resultList) {
            Integer area = (Integer) resultMap.get("area");
            String areaName = AreaUtils.format(area, "-");
            resultMap.put("area", areaName);
        }
        return resultList;
    }

    @Override
    public Long createOrUpdateResult(VehicleCompareResultSaveReqVO createReqVO) {
        // 插入
        VehicleCompareResultDO vehicleCompareResult = BeanUtils.toBean(createReqVO, VehicleCompareResultDO.class);
        vehicleCompareResultMapper.insertOrUpdateResult(vehicleCompareResult);
        // 返回
        return vehicleCompareResult.getId();
    }

    @Override
    public List<Map<String, Object>> getWarning(String type) {
        // 查询并获取当前正在进行的订单
        PageResult<OperateDepartDO> operateDepartDOPageResult = operateDepartMapper.selectCurrentOrders(new OperatePayPageReqVO());

        List<OperateDepartDO> departDOS = operateDepartDOPageResult.getList();

        List<OperatePayRespVO> operatePayRespVOS = departDOS.stream().map(departDO -> {
            OperatePayDO operatePayDO = operatePayMapper.selectOne("order_id", departDO.getOrderId());
            OperatePayRespVO operatePayRespVO;
            if (operatePayDO == null) {
                operatePayRespVO = BeanUtils.toBean(departDO, OperatePayRespVO.class);
            } else {
                operatePayRespVO = BeanUtils.toBean(operatePayDO, OperatePayRespVO.class);
            }

            if (operatePayRespVO == null) {
                return null;
            }

            OrderCreateDO orderCreateDO = orderMapper.selectCreateByOrderId(departDO.getOrderId());

            if (orderCreateDO != null) {
                BeanUtils.copyProperties(orderCreateDO, operatePayRespVO);
                operatePayRespVO.setDepArea(orderCreateDO.getDeparture());
                operatePayRespVO.setDestArea(orderCreateDO.getDestination());
            }

            String companyId = operatePayRespVO.getCompanyId();
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(companyId);
            if (companyInfo != null) {
                operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
                operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
            String licenseId = operatePayRespVO.getLicenseId();
            String vehicleNo = operatePayRespVO.getVehicleNo();
            DriverInfoDetailRespVO driverDetail = driverInfoService.getDriverDetail(companyId, licenseId);
            if (driverDetail != null) {
                operatePayRespVO.setDriverName(driverDetail.getDriverName());
            }
            if (!StrUtil.isEmpty(licenseId)) {
                AdlDriverDO adlDriverByLicenseNo = adlDriverService.getAdlDriverByLicenseNo(licenseId);
                operatePayRespVO.setDriverStatus(adlDriverByLicenseNo != null);
            }
            if (!StrUtil.isEmpty(vehicleNo)) {
                AdlVehicleDO adlVehicleByPlateNo = adlVehicleService.getAdlVehicleByPlateNo(vehicleNo);
                operatePayRespVO.setVehicleStatus(adlVehicleByPlateNo != null);
            }
            operatePayRespVO.setId(departDO.getId());

            return operatePayRespVO;
        }).collect(Collectors.toList());

        // 根据 type 进行过滤，如果 type 为 "vehicle"，则只保留车辆信息异常的记录（vehicleStatus 为 false）
        // 如果 type 为 "driver"，则只保留司机信息异常的记录（driverStatus 为 false）
        // 如果 type 为 "all"，则保留司机和车辆信息均异常
        if (type.equals("vehicle")) {
            operatePayRespVOS = operatePayRespVOS.stream()
                    .filter(vo -> vo != null && !vo.isVehicleStatus())
                    .collect(Collectors.toList());
        } else if (type.equals("driver")) {
            operatePayRespVOS = operatePayRespVOS.stream()
                    .filter(vo -> vo != null && !vo.isDriverStatus())
                    .collect(Collectors.toList());
        } else if (type.equals("all")) {
            operatePayRespVOS = operatePayRespVOS.stream()
                    .filter(vo -> vo != null && !vo.isDriverStatus() && !vo.isVehicleStatus())
                    .collect(Collectors.toList());
        }

        // 转换为所需的 Map 列表格式，最多只保留50条数据
        List<Map<String, Object>> result = operatePayRespVOS.stream()
                .limit(50)
                .map(vo -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("order_id", vo.getOrderId());
                    map.put("vehicle_no", vo.getVehicleNo());
                    map.put("licenseId", vo.getLicenseId());
                    map.put("driverName", vo.getDriverName());
                    map.put("companyName", vo.getCompanyName());
                    map.put("companyNameAlias", vo.getCompanyNameAlias());
                    map.put("update_time", vo.getDepTime());
                    map.put("depArea", vo.getDepArea());
                    map.put("destArea", vo.getDestArea());
                    map.put("driverStatus", vo.isDriverStatus());
                    map.put("vehicleStatus", vo.isVehicleStatus());
                    return map;
                })
                .collect(Collectors.toList());
        return result;
//        return vehicleCompareResultMapper.selectMaps(
//                new QueryWrapper<VehicleCompareResultDO>()
//                        .ne("result_code", 0)
//                        .select("vehicle_no", "order_id", "update_time")
//                        .orderByDesc("update_time") // 按数量降序
//                        .last("LIMIT 100")
//        );
    }

    private void dataConvert(VehicleCompareResultDO vehicleCompareResultDO) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(vehicleCompareResultDO.getDiffDetail());

        List<Map<String, Object>> resultList = new ArrayList<>();

        for (Iterator<String> it = root.fieldNames(); it.hasNext(); ) {
            String key = it.next();
            JsonNode diffNode = root.get(key);

            Object adl = formatDateNode(diffNode.get("adlValue"));
            Object base = formatDateNode(diffNode.get("baseValue"));

            Map<String, Object> item = new HashMap<>();
            item.put("name", key);
            item.put("adl", adl);
            item.put("base", base);

            resultList.add(item);
        }

        String resultJson = mapper.writeValueAsString(resultList);
        vehicleCompareResultDO.setDiffDetail(resultJson);
    }

    private static Object formatDateNode(JsonNode node) {
        final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (node != null && node.isArray() && node.size() == 3) {
            int year = node.get(0).asInt();
            int month = node.get(1).asInt();
            int day = node.get(2).asInt();
            LocalDate date = LocalDate.of(year, month, day);
            return date.format(FORMATTER);
        } else if (node != null && node.isValueNode()) {
            return node.asText();
        }
        return null;
    }
}
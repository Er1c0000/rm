package top.rangming.nrv.module.nrv.admin.service.contrast;

import cn.hutool.core.collection.CollUtil;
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
import java.util.function.Function;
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
    public VehicleCompareResultDO getVehicleCompareResultByNo(String vehicleId) {
        return vehicleCompareResultMapper.selectOne(
                new LambdaQueryWrapper<VehicleCompareResultDO>()
                        .eq(VehicleCompareResultDO::getVehicleNo, vehicleId)
                        .eq(VehicleCompareResultDO::getDeleted, false)
                        .orderByDesc(VehicleCompareResultDO::getUpdateTime)
                        .last("LIMIT 1")
        );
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
        OperatePayPageReqVO reqVO = new OperatePayPageReqVO();
        reqVO.setPageSize(10000);

        // 1. 查询订单数据
        PageResult<OperateDepartDO> operateDepartDOPageResult = operateDepartMapper.selectPage(reqVO);
        List<OperateDepartDO> departDOS = operateDepartDOPageResult.getList();

        if (CollUtil.isEmpty(departDOS)) {
            return Collections.emptyList();
        }

        // 2. 批量查询支付信息
        List<String> orderIds = departDOS.stream()
                .map(OperateDepartDO::getOrderId)
                .collect(Collectors.toList());
        List<OperatePayDO> operatePayDOS = operatePayMapper.selectList("order_id", orderIds);
        Map<String, OperatePayDO> payMap = operatePayDOS.stream()
                .collect(Collectors.toMap(OperatePayDO::getOrderId, Function.identity(), (v1, v2) -> v1));

        // 3. 收集所有需要查询的 licenseId 和 vehicleNo
        Set<String> licenseIds = new HashSet<>();
        Set<String> vehicleNos = new HashSet<>();

        for (OperateDepartDO departDO : departDOS) {
            OperatePayDO payDO = payMap.get(departDO.getOrderId());

            String licenseId = payDO != null ? payDO.getLicenseId() : departDO.getLicenseId();
            String vehicleNo = payDO != null ? payDO.getVehicleNo() : departDO.getVehicleNo();

            if (StrUtil.isNotEmpty(licenseId)) {
                licenseIds.add(licenseId);
            }
            if (StrUtil.isNotEmpty(vehicleNo)) {
                vehicleNos.add(vehicleNo);
            }
        }

        // 4. 批量查询司机和车辆信息
        Map<String, Boolean> driverStatusMap = new HashMap<>();
        if (!licenseIds.isEmpty()) {
            List<AdlDriverDO> drivers = adlDriverService.getAdlDriversByLicenseNos(new ArrayList<>(licenseIds));
            Set<String> existDriverIds = drivers.stream()
                    .map(AdlDriverDO::getLicenseNo)
                    .collect(Collectors.toSet());
            licenseIds.forEach(id -> driverStatusMap.put(id, existDriverIds.contains(id)));
        }

        Map<String, Boolean> vehicleStatusMap = new HashMap<>();
        if (!vehicleNos.isEmpty()) {
            List<AdlVehicleDO> vehicles = adlVehicleService.getAdlVehiclesByPlateNos(new ArrayList<>(vehicleNos));
            Set<String> existVehicleNos = vehicles.stream()
                    .map(AdlVehicleDO::getPlateNo)
                    .collect(Collectors.toSet());
            vehicleNos.forEach(no -> vehicleStatusMap.put(no, existVehicleNos.contains(no)));
        }

        // 5. 组装结果并过滤（在一次循环中完成）
        List<Map<String, Object>> result = new ArrayList<>();

        for (OperateDepartDO departDO : departDOS) {
            if (result.size() >= 50) {
                break; // 提前退出，不需要处理更多数据
            }

            OperatePayDO payDO = payMap.get(departDO.getOrderId());

            String licenseId = payDO != null ? payDO.getLicenseId() : departDO.getLicenseId();
            String vehicleNo = payDO != null ? payDO.getVehicleNo() : departDO.getVehicleNo();

            boolean driverStatus = StrUtil.isNotEmpty(licenseId) &&
                    driverStatusMap.getOrDefault(licenseId, false);
            boolean vehicleStatus = StrUtil.isNotEmpty(vehicleNo) &&
                    vehicleStatusMap.getOrDefault(vehicleNo, false);

            // 根据 type 过滤
            boolean shouldInclude = false;
            if ("vehicle".equals(type)) {
                shouldInclude = !vehicleStatus && driverStatus;
            } else if ("driver".equals(type)) {
                shouldInclude = !driverStatus && vehicleStatus;
            } else if ("all".equals(type)) {
                shouldInclude = !driverStatus && !vehicleStatus;
            }

            if (shouldInclude) {
                Map<String, Object> map = new HashMap<>();
                map.put("order_id", departDO.getOrderId());
                map.put("vehicle_no", vehicleNo);
                map.put("update_time", departDO.getDepTime());
                map.put("driverStatus", driverStatus);
                map.put("vehicleStatus", vehicleStatus);
                result.add(map);
            }
        }

        return result;
    }

//    @Override
//    public List<Map<String, Object>> getWarning(String type) {
//        OperatePayPageReqVO reqVO = new OperatePayPageReqVO();
//        reqVO.setPageSize(1000);
//        // 查询并获取当前正在进行的订单
//        PageResult<OperateDepartDO> operateDepartDOPageResult = operateDepartMapper.selectPage(reqVO);
//        List<OperateDepartDO> departDOS = operateDepartDOPageResult.getList();
//
//        List<OperatePayRespVO> operatePayRespVOS = departDOS.stream().map(departDO -> {
//            OperatePayDO operatePayDO = operatePayMapper.selectOne("order_id", departDO.getOrderId());
//            OperatePayRespVO operatePayRespVO;
//            if (operatePayDO == null) {
//                operatePayRespVO = BeanUtils.toBean(departDO, OperatePayRespVO.class);
//            } else {
//                operatePayRespVO = BeanUtils.toBean(operatePayDO, OperatePayRespVO.class);
//            }
//
//            if (operatePayRespVO == null) {
//                return null;
//            }
//
//            String licenseId = operatePayRespVO.getLicenseId();
//            String vehicleNo = operatePayRespVO.getVehicleNo();
//
//            if (!StrUtil.isEmpty(licenseId)) {
//                AdlDriverDO adlDriverByLicenseNo = adlDriverService.getAdlDriverByLicenseNo(licenseId);
//                operatePayRespVO.setDriverStatus(adlDriverByLicenseNo != null);
//            }
//
//            if (!StrUtil.isEmpty(vehicleNo)) {
//                AdlVehicleDO adlVehicleByPlateNo = adlVehicleService.getAdlVehicleByPlateNo(vehicleNo);
//                operatePayRespVO.setVehicleStatus(adlVehicleByPlateNo != null);
//            }
//
//            return operatePayRespVO;
//        }).collect(Collectors.toList());
//
//        // 过滤逻辑
//        if (type.equals("vehicle")) {
//            operatePayRespVOS = operatePayRespVOS.stream()
//                    .filter(vo -> vo != null && !vo.isVehicleStatus() && vo.isDriverStatus())
//                    .collect(Collectors.toList());
//        } else if (type.equals("driver")) {
//            operatePayRespVOS = operatePayRespVOS.stream()
//                    .filter(vo -> vo != null && !vo.isDriverStatus() && vo.isVehicleStatus())
//                    .collect(Collectors.toList());
//        } else if (type.equals("all")) {
//            operatePayRespVOS = operatePayRespVOS.stream()
//                    .filter(vo -> vo != null && !vo.isDriverStatus() && !vo.isVehicleStatus())
//                    .collect(Collectors.toList());
//        }
//
//        // 转换为所需的 Map 列表格式，最多只保留50条数据
//        List<Map<String, Object>> result = operatePayRespVOS.stream()
//                .limit(50)
//                .map(vo -> {
//                    Map<String, Object> map = new HashMap<>();
//                    map.put("order_id", vo.getOrderId());
//                    map.put("vehicle_no", vo.getVehicleNo());
//                    map.put("update_time", vo.getDepTime());
//                    map.put("driverStatus", vo.isDriverStatus());
//                    map.put("vehicleStatus", vo.isVehicleStatus());
//                    return map;
//                })
//                .collect(Collectors.toList());
//        return result;
//    }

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
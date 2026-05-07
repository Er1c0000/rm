package top.rangming.nrv.module.nrv.admin.service.operate;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverInfoDetailRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.ProgressPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareLicenseDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareNoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateArriveDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCancelDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCreateDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderMatchDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.DriverCompareLicenseMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.contrast.VehicleCompareNoMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.operate.OperatePayMapper;
import top.rangming.nrv.module.nrv.admin.dal.mysql.order.OrderMapper;
import top.rangming.nrv.module.nrv.admin.service.adl.driver.AdlDriverService;
import top.rangming.nrv.module.nrv.admin.service.adl.vehicle.AdlVehicleService;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;
import top.rangming.nrv.module.nrv.admin.service.info.DriverInfoService;
import top.rangming.nrv.module.nrv.admin.service.position.PositionVehicleService;
import top.rangming.nrv.module.nrv.admin.service.progress.ProgressService;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class OperatePayServiceImpl implements OperatePayService {

    @Resource
    private OperatePayMapper operatePayMapper;
    @Resource
    private CompanyInfoService companyInfoService;
    @Resource
    private OperateDepartService operateDepartService;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private AdlVehicleService adlVehicleService;
    @Resource
    private AdlDriverService adlDriverService;
    @Resource
    private DriverInfoService driverInfoService;
    @Resource
    private ProgressService progressService;
    @Resource
    private PositionVehicleService positionVehicleService;
    @Resource
    private VehicleCompareNoMapper vehicleCompareNoMapper;
    @Resource
    private DriverCompareLicenseMapper driverCompareLicenseMapper;


    @Override
    public PageResult<OperatePayRespVO> getOperatePayPage(OperatePayPageReqVO reqVO) {
        PageResult<OperatePayDO> operatePayDOPageResult = operatePayMapper.selectPage(reqVO);
        PageResult<OperatePayRespVO> operatePayRespVOPageResult = BeanUtils.toBean(operatePayDOPageResult, OperatePayRespVO.class);
        List<OperatePayRespVO> operatePayRespVOS = operatePayRespVOPageResult.getList();
        for (OperatePayRespVO operatePayRespVO : operatePayRespVOS) {
            // 从order_create表中查询order_time
            OrderCreateDO orderCreateDO = orderMapper.selectCreateByOrderId(operatePayRespVO.getOrderId());
            if (orderCreateDO != null && orderCreateDO.getOrderTime() != null) {
                operatePayRespVO.setOrderTime(orderCreateDO.getOrderTime());
            }

            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(operatePayRespVO.getCompanyId());
            if (companyInfo != null) {
                operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
                operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
            String licenseId = operatePayRespVO.getLicenseId();
            String vehicleNo = operatePayRespVO.getVehicleNo();

            AdlDriverDO adlDriverByLicenseNo = adlDriverService.getAdlDriverByLicenseNo(licenseId);
            operatePayRespVO.setDriverStatus(adlDriverByLicenseNo != null);

            AdlVehicleDO adlVehicleByPlateNo = adlVehicleService.getAdlVehicleByPlateNo(vehicleNo);
            operatePayRespVO.setVehicleStatus(adlVehicleByPlateNo != null);
        }
        return operatePayRespVOPageResult;
    }

    @Override
    public Map<String, Object> getOperatePay(String orderId) {
        Map<String, Object> resultMap = new HashMap<>();

        // 1. 查询所有相关信息
        OperatePayDO operatePayDO = operatePayMapper.selectOne("order_id", orderId);
        OperateArriveDO operateArriveDO = operatePayMapper.selectArriveByOrderId(orderId);
        OperateDepartDO operateDepartDO = operateDepartService.selectDepartByOrderId(orderId);
        OrderCancelDO orderCancelDO = orderMapper.selectCancelByOrderId(orderId);
        OrderCreateDO orderCreateDO = orderMapper.selectCreateByOrderId(orderId);
        OrderMatchDO orderMatchDO = orderMapper.selectMatchByOrderId(orderId);

        // 2. 确定 companyId，优先从 operatePayDO 获取，如果不存在则从其他对象获取
        String companyId = null;
        if (operatePayDO != null) {
            companyId = operatePayDO.getCompanyId();
        } else if (orderCreateDO != null) {
            companyId = orderCreateDO.getCompanyId();
        } else if (orderCancelDO != null) {
            companyId = orderCancelDO.getCompanyId();
        } // 可以根据需要添加更多回退选项

        // 3. 获取公司信息
        CompanyInfoDO companyInfo = null;
        if (companyId != null) {
            companyInfo = companyInfoService.getCompanyInfo(companyId);
        }

        // 4. 组装返回结果
        // 处理 operatePay
        if (operatePayDO != null) {
            OperatePayRespVO operatePayRespVO = BeanUtils.toBean(operatePayDO, OperatePayRespVO.class);
            if (companyInfo != null) {
                operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
                operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
            resultMap.put("operatePay", operatePayRespVO);
        } else {
            resultMap.put("operatePay", null);
        }

        // 处理 operateArrive
        if (operateArriveDO != null) {
            if (companyInfo != null) {
                operateArriveDO.setCompanyName(companyInfo.getCompanyName());
                operateArriveDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
        }
        resultMap.put("operateArrive", operateArriveDO);

        // 处理 operateDepart
        if (operateDepartDO != null) {
            OperateDepartVO operateDepartVO = BeanUtils.toBean(operateDepartDO, OperateDepartVO.class);
            if (companyInfo != null) {
                operateDepartVO.setCompanyName(companyInfo.getCompanyName());
                operateDepartVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
            resultMap.put("operateDepart", operateDepartVO);
        } else {
            resultMap.put("operateDepart", null);
        }

        // 处理 orderCancel
        if (orderCancelDO != null) {
            if (companyInfo != null) {
                orderCancelDO.setCompanyName(companyInfo.getCompanyName());
                orderCancelDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
        }
        resultMap.put("orderCancel", orderCancelDO);

        // 处理 orderCreate
        if (orderCreateDO != null) {
            if (companyInfo != null) {
                orderCreateDO.setCompanyName(companyInfo.getCompanyName());
                orderCreateDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
        }
        resultMap.put("orderCreate", orderCreateDO);

        // 处理 orderMatch
        if (orderMatchDO != null) {
            if (companyInfo != null) {
                orderMatchDO.setCompanyName(companyInfo.getCompanyName());
                orderMatchDO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }
        }
        resultMap.put("orderMatch", orderMatchDO);

        return resultMap;
    }


    @Override
    public List<Map<String, Object>> getDayOrderSort() {
        LocalDateTime startTime = LocalDate.now().minusDays(2).atStartOfDay();
        LocalDateTime endTime = LocalDate.now().atTime(23, 59, 59);
        return operatePayMapper.countByCompany(startTime, endTime);
    }

    @Override
    public OperatePayDO getOperatePayByOrderId(String orderId) {
        return operatePayMapper.selectOne("order_id", orderId);
    }

    @Override
    public PageResult<OperatePayRespVO> getOperateDepPage(OperatePayPageReqVO reqVO) {
        // 1. 分页查询主数据
        PageResult<OperateDepartDO> operateDepartDOPageResult;
        if (reqVO.getCurrent() != null) {
            operateDepartDOPageResult = operateDepartService.pageByOperatePayReqVOCurrent(reqVO);
        } else {
            operateDepartDOPageResult = operateDepartService.pageByOperatePayReqVO(reqVO);
        }

        List<OperateDepartDO> departDOS = operateDepartDOPageResult.getList();
        if (CollUtil.isEmpty(departDOS)) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }

        // 2. 收集所有需要查询的ID
        List<String> orderIds = departDOS.stream()
                .map(OperateDepartDO::getOrderId)
                .collect(Collectors.toList());

        // 3. 批量查询所有关联数据
        // 3.1 批量查询 OperatePayDO
        Map<String, OperatePayDO> payMap = batchGetOperatePayByOrderIds(orderIds);

        // 3.2 批量查询 OrderCreateDO
        Map<String, OrderCreateDO> orderCreateMap = batchGetOrderCreateByOrderIds(orderIds);

        // 3.3 收集第二轮需要查询的ID（从 pay 和 depart 中获取）
        Set<String> companyIds = new HashSet<>();
        Set<String> licenseIds = new HashSet<>();
        Set<String> vehicleNos = new HashSet<>();

        for (OperateDepartDO departDO : departDOS) {
            OperatePayDO payDO = payMap.get(departDO.getOrderId());

            // 优先从 payDO 获取，如果没有则从 departDO 获取（如果 departDO 有这些字段的话）
            String companyId = payDO != null ? payDO.getCompanyId() : null;
            String licenseId = payDO != null ? payDO.getLicenseId() : null;
            String vehicleNo = payDO != null ? payDO.getVehicleNo() : null;

            // 如果 payDO 为空，检查 departDO 是否有这些字段
            if (companyId == null && departDO.getCompanyId() != null) {
                companyId = departDO.getCompanyId();
            }
            if (licenseId == null && departDO.getLicenseId() != null) {
                licenseId = departDO.getLicenseId();
            }
            if (vehicleNo == null && departDO.getVehicleNo() != null) {
                vehicleNo = departDO.getVehicleNo();
            }

            if (StrUtil.isNotEmpty(companyId)) {
                companyIds.add(companyId);
            }
            if (StrUtil.isNotEmpty(licenseId)) {
                licenseIds.add(licenseId);
            }
            if (StrUtil.isNotEmpty(vehicleNo)) {
                vehicleNos.add(vehicleNo);
            }
        }


        // 3.4 批量查询公司信息
        Map<String, CompanyInfoDO> companyMap = batchGetCompanyInfo(companyIds);

        // 3.5 批量查询司机详情
        Map<String, DriverInfoDetailRespVO> driverDetailMap = batchGetDriverDetails(companyIds, licenseIds);

        // 3.6 批量查询司机状态
        Map<String, Boolean> driverStatusMap = batchGetDriverStatus(licenseIds);

        // 3.7 批量查询车辆状态
        Map<String, Boolean> vehicleStatusMap = batchGetVehicleStatus(vehicleNos);

        // 注意：车辆位置查询保持单个查询，在组装时处理

        // 4. 组装结果
        List<OperatePayRespVO> operatePayRespVOS = departDOS.stream().map(departDO -> {
            OperatePayDO operatePayDO = payMap.get(departDO.getOrderId());

            OperatePayRespVO operatePayRespVO;
            if (operatePayDO == null) {
                operatePayRespVO = BeanUtils.toBean(departDO, OperatePayRespVO.class);
            } else {
                operatePayRespVO = BeanUtils.toBean(operatePayDO, OperatePayRespVO.class);
            }

            if (operatePayRespVO == null) {
                return null;
            }

            // 4.1 填充订单创建信息
            OrderCreateDO orderCreateDO = orderCreateMap.get(departDO.getOrderId());
            if (orderCreateDO != null) {
                BeanUtils.copyProperties(orderCreateDO, operatePayRespVO);
                operatePayRespVO.setDepArea(orderCreateDO.getDeparture());
                operatePayRespVO.setDestArea(orderCreateDO.getDestination());
            }

            // 4.2 填充公司信息
            String companyId = operatePayRespVO.getCompanyId();
            if (StrUtil.isNotEmpty(companyId)) {
                CompanyInfoDO companyInfo = companyMap.get(companyId);
                if (companyInfo != null) {
                    operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
                    operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
                }
            }

            // 4.3 填充司机信息
            String licenseId = operatePayRespVO.getLicenseId();
            if (StrUtil.isNotEmpty(licenseId)) {
                String driverKey = companyId + "_" + licenseId;
                DriverInfoDetailRespVO driverDetail = driverDetailMap.get(driverKey);
                if (driverDetail != null) {
                    operatePayRespVO.setDriverName(driverDetail.getDriverName());
                }
                operatePayRespVO.setDriverStatus(driverStatusMap.getOrDefault(licenseId, false));
            }

            // 4.4 填充车辆信息
            String vehicleNo = operatePayRespVO.getVehicleNo();
            if (StrUtil.isNotEmpty(vehicleNo)) {
                operatePayRespVO.setVehicleStatus(vehicleStatusMap.getOrDefault(vehicleNo, false));

                // 车辆位置保持单个查询（无法批量优化）
                PositionVehicleDO positionVehicleDO = positionVehicleService.getPositionByVehicleNo(vehicleNo);
                if (positionVehicleDO != null && positionVehicleDO.getPosition() != null) {
                    operatePayRespVO.setPosition(positionVehicleDO.getPosition());
                }
            }

            operatePayRespVO.setId(departDO.getId());
            return operatePayRespVO;

        }).filter(Objects::nonNull).collect(Collectors.toList());

        return new PageResult<>(operatePayRespVOS, operateDepartDOPageResult.getTotal());
    }


    @Override
    public PageResult<UnifiedOrderRespVO> getUnifiedOrderPage(OperatePayPageReqVO reqVO) {
        // 先获取所有数据（不分页）
        // 查询 OperatePayDO 所有数据
        OperatePayPageReqVO allPayReqVO = new OperatePayPageReqVO();
        BeanUtils.copyProperties(reqVO, allPayReqVO);
        allPayReqVO.setPageNo(1);
        allPayReqVO.setPageSize(Integer.MAX_VALUE); // 获取所有数据
        PageResult<OperatePayDO> operatePayDOPageResult = operatePayMapper.selectPage(allPayReqVO);

        // 查询 ProgressDO 所有数据
        ProgressPageReqVO allProgressReqVO = new ProgressPageReqVO();
        BeanUtils.copyProperties(reqVO, allProgressReqVO);
        allProgressReqVO.setPageNo(1);
        allProgressReqVO.setPageSize(Integer.MAX_VALUE); // 获取所有数据
        PageResult<ProgressDO> progressDOPageResult = progressService.getProgressPage(allProgressReqVO);

        // 合并所有数据
        List<UnifiedOrderRespVO> unifiedOrders = new ArrayList<>();

        // 处理 OperatePayDO 数据
        List<OperatePayRespVO> operatePayRespVOS = BeanUtils.toBean(operatePayDOPageResult.getList(), OperatePayRespVO.class);
        for (OperatePayRespVO operatePayRespVO : operatePayRespVOS) {
            // 从 order_create 表中查询 order_time
            OrderCreateDO orderCreateDO = orderMapper.selectCreateByOrderId(operatePayRespVO.getOrderId());
            if (orderCreateDO != null && orderCreateDO.getOrderTime() != null) {
                operatePayRespVO.setOrderTime(orderCreateDO.getOrderTime());
            }

            // 设置公司信息
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(operatePayRespVO.getCompanyId());
            if (companyInfo != null) {
                operatePayRespVO.setCompanyName(companyInfo.getCompanyName());
                operatePayRespVO.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }

            // 设置司机和车辆状态
            String licenseId = operatePayRespVO.getLicenseId();
            String vehicleNo = operatePayRespVO.getVehicleNo();

            AdlDriverDO adlDriverByLicenseNo = adlDriverService.getAdlDriverByLicenseNo(licenseId);
            operatePayRespVO.setDriverStatus(adlDriverByLicenseNo != null);

            AdlVehicleDO adlVehicleByPlateNo = adlVehicleService.getAdlVehicleByPlateNo(vehicleNo);
            operatePayRespVO.setVehicleStatus(adlVehicleByPlateNo != null);

            // 转换为统一 VO
            UnifiedOrderRespVO unifiedOrder = new UnifiedOrderRespVO();
            BeanUtils.copyProperties(operatePayRespVO, unifiedOrder);
            unifiedOrder.setOrderType(2); // 已支付订单
            unifiedOrders.add(unifiedOrder);
        }

        // 处理 ProgressDO 数据
        List<ProgressDO> progressDOS = progressDOPageResult.getList();
        for (ProgressDO progressDO : progressDOS) {
            //查询is_order_create，如果为0，就不添加这条数据
            if (progressDO.getIsOrderCreate() == 0) {
                continue;
            }
            UnifiedOrderRespVO unifiedOrder = new UnifiedOrderRespVO();
            BeanUtils.copyProperties(progressDO, unifiedOrder);
            unifiedOrder.setOrderType(1); // 预约订单

            //将ProgressDO中departure,destination，address的赋给depArea,destArea，onArea
            unifiedOrder.setDepArea(progressDO.getDeparture());
            unifiedOrder.setDestArea(progressDO.getDestination());
            unifiedOrder.setOnArea(progressDO.getAddress());

            // 设置公司信息
            CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(progressDO.getCompanyId());
            if (companyInfo != null) {
                unifiedOrder.setCompanyName(companyInfo.getCompanyName());
                unifiedOrder.setCompanyNameAlias(companyInfo.getCompanyNameAlias());
            }

            // 设置订单类型为进度订单
            unifiedOrders.add(unifiedOrder);
        }

        // 排序
        unifiedOrders.sort((o1, o2) -> {
            Long time1 = o1.getOrderTime() != null ? o1.getOrderTime() : 0L;
            Long time2 = o2.getOrderTime() != null ? o2.getOrderTime() : 0L;
            return time2.compareTo(time1); // 降序排序
        });

        // 计算总数量
        int total = unifiedOrders.size();

        // 应用分页截取
        int start = (reqVO.getPageNo() - 1) * reqVO.getPageSize();
        int end = Math.min(start + reqVO.getPageSize(), unifiedOrders.size());

        List<UnifiedOrderRespVO> pagedOrders = new ArrayList<>();
        if (start < unifiedOrders.size()) {
            pagedOrders = unifiedOrders.subList(start, end);
        }

        // 构造最终的分页结果
        PageResult<UnifiedOrderRespVO> result = new PageResult<>();
        result.setList(pagedOrders);
        result.setTotal((long) total);

        return result;
    }

    @Override
    public Map<String, Map<String, Map<String, List<OrderCompareVO>>>> getComparePage(OperatePayPageReqVO reqVO) {
        // 1. 根据传入的参数查询 operate_depart 表
        List<OperateDepartDO> departList = operateDepartService.selectDepartsByConditions(reqVO);

        if (CollUtil.isEmpty(departList)) {
            return Collections.emptyMap();
        }

        // 判断是否按公司查询
        boolean isCompanyQuery = StrUtil.isNotEmpty(reqVO.getCompanyId());

        if (isCompanyQuery) {
            // 按公司查询：只返回统计数据
            return buildCompanyStatData(departList, reqVO.getCompanyId());
        } else {
            // 非公司查询：返回详细订单数据
            return buildDetailOrderData(departList);
        }
    }


    /**
     * 构建公司统计数据（只保留 companyId、depTime、totalCount）
     */
    private Map<String, Map<String, Map<String, List<OrderCompareVO>>>> buildCompanyStatData(List<OperateDepartDO> departList, String companyId) {
        // 按年-月-日分组统计数量
        Map<String, Map<String, Map<String, Integer>>> groupedCount = new TreeMap<>();

        for (OperateDepartDO depart : departList) {
            String depTimeStr = String.valueOf(depart.getDepTime());
            if (depTimeStr.length() < 8) {
                continue;
            }

            String year = depTimeStr.substring(0, 4);
            String month = depTimeStr.substring(4, 6);
            String day = depTimeStr.substring(6, 8);

            // 统计每天的订单数量
            groupedCount
                    .computeIfAbsent(year, k -> new TreeMap<>())
                    .computeIfAbsent(month, k -> new TreeMap<>())
                    .merge(day, 1, Integer::sum);
        }

        // 构建返回结果
        Map<String, Map<String, Map<String, List<OrderCompareVO>>>> result = new TreeMap<>();

        groupedCount.forEach((year, monthMap) ->
                monthMap.forEach((month, dayMap) ->
                        dayMap.forEach((day, count) -> {
                            // 创建统计VO，只设置 companyId、depTime、totalCount
                            OrderCompareVO statVO = new OrderCompareVO();
                            statVO.setCompanyId(companyId);
                            String depTime = year + month + day;
                            statVO.setDepTime(depTime);
                            statVO.setTotalCount(count);
                            // 设置当天的起止时间
                            Long startTime = Long.parseLong(depTime + "000000");  // 当天开始时间：时分秒为000000
                            Long endTime = Long.parseLong(depTime + "235959");    // 当天结束时间：时分秒为235959
                            statVO.setOrderTime(new Long[]{startTime, endTime});

                            result
                                    .computeIfAbsent(year, k -> new TreeMap<>())
                                    .computeIfAbsent(month, k -> new TreeMap<>())
                                    .computeIfAbsent(day, k -> new ArrayList<>())
                                    .add(statVO);  // 统计信息也放在 List 中
                        })
                )
        );

        return new HashMap<>(result);
    }


    /**
     * 构建详细订单数据（返回具体订单列表）
     */
    private Map<String, Map<String, Map<String, List<OrderCompareVO>>>> buildDetailOrderData(List<OperateDepartDO> departList) {
        // 收集所有需要查询的 licenseId 和 vehicleNo
        Set<String> licenseNos = new HashSet<>();
        Set<String> vehicleNos = new HashSet<>();

        for (OperateDepartDO depart : departList) {
            if (StrUtil.isNotEmpty(depart.getLicenseId())) {
                licenseNos.add(depart.getLicenseId());
            }
            if (StrUtil.isNotEmpty(depart.getVehicleNo())) {
                vehicleNos.add(depart.getVehicleNo());
            }
        }

        // 批量查询驾驶员和车辆的资质状态
        Map<String, Boolean> driverQualificationMap = batchGetDriverQualification(licenseNos);
        Map<String, Boolean> vehicleQualificationMap = batchGetVehicleQualification(vehicleNos);

        // 按照年-月-日进行分组
        Map<String, Map<String, Map<String, List<OrderCompareVO>>>> groupedData =
                new TreeMap<>();

        for (OperateDepartDO depart : departList) {
            String depTimeStr = String.valueOf(depart.getDepTime());
            if (depTimeStr.length() < 8) {
                continue;
            }

            String year = depTimeStr.substring(0, 4);
            String month = depTimeStr.substring(4, 6);
            String day = depTimeStr.substring(6, 8);

            // 构建 OrderCompareVO（包含所有字段）
            OrderCompareVO orderCompareVO = new OrderCompareVO();
            orderCompareVO.setDepTime(depTimeStr);
            orderCompareVO.setOrderId(depart.getOrderId());
            orderCompareVO.setDriverStatus(
                    driverQualificationMap.getOrDefault(depart.getLicenseId(), false)
            );
            orderCompareVO.setVehicleStatus(
                    vehicleQualificationMap.getOrDefault(depart.getVehicleNo(), false)
            );
            // companyId 和 totalCount 不设置，序列化时会被忽略

            groupedData
                    .computeIfAbsent(year, k -> new TreeMap<>())
                    .computeIfAbsent(month, k -> new TreeMap<>())
                    .computeIfAbsent(day, k -> new ArrayList<>())
                    .add(orderCompareVO);
        }

        // 对每一天的订单按照时间升序排序
        groupedData.forEach((year, monthMap) ->
                monthMap.forEach((month, dayMap) ->
                        dayMap.forEach((day, orders) ->
                                orders.sort((o1, o2) -> o1.getDepTime().compareTo(o2.getDepTime())) // o1 与 o2 对调位置
                        )
                )
        );

        return new HashMap<>(groupedData);
    }

    // ==================== 批量查询方法 ====================

    /**
     * 批量查询支付信息
     */
    private Map<String, OperatePayDO> batchGetOperatePayByOrderIds(List<String> orderIds) {
        if (CollUtil.isEmpty(orderIds)) {
            return Collections.emptyMap();
        }
        List<OperatePayDO> list = operatePayMapper.selectList("order_id", orderIds);
        return list.stream().collect(Collectors.toMap(
                OperatePayDO::getOrderId,
                Function.identity(),
                (v1, v2) -> v1
        ));
    }

    /**
     * 批量查询订单创建信息
     */
    private Map<String, OrderCreateDO> batchGetOrderCreateByOrderIds(List<String> orderIds) {
        if (CollUtil.isEmpty(orderIds)) {
            return Collections.emptyMap();
        }
        // 需要在 OrderMapper 中添加批量查询方法
        List<OrderCreateDO> list = orderMapper.selectCreateByOrderIds(orderIds);
        return list.stream().collect(Collectors.toMap(
                OrderCreateDO::getOrderId,
                Function.identity(),
                (v1, v2) -> v1
        ));
    }

    /**
     * 批量查询公司信息
     */
    private Map<String, CompanyInfoDO> batchGetCompanyInfo(Set<String> companyIds) {
        if (CollUtil.isEmpty(companyIds)) {
            return Collections.emptyMap();
        }
        List<CompanyInfoDO> list = companyInfoService.batchGetCompanyInfo(new ArrayList<>(companyIds));
        return list.stream().collect(Collectors.toMap(
                CompanyInfoDO::getCompanyId,
                Function.identity(),
                (v1, v2) -> v1
        ));
    }

    /**
     * 批量查询司机详情
     */
    private Map<String, DriverInfoDetailRespVO> batchGetDriverDetails(Set<String> companyIds, Set<String> licenseIds) {
        if (CollUtil.isEmpty(companyIds) || CollUtil.isEmpty(licenseIds)) {
            return Collections.emptyMap();
        }
        // 需要在 DriverInfoService 中添加批量查询方法
        List<DriverInfoDetailRespVO> list = driverInfoService.batchGetDriverDetails(
                new ArrayList<>(companyIds),
                new ArrayList<>(licenseIds)
        );
        return list.stream().collect(Collectors.toMap(
                driver -> driver.getCompanyId() + "_" + driver.getLicenseId(),
                Function.identity(),
                (v1, v2) -> v1
        ));
    }

    /**
     * 批量查询司机状态
     */
    private Map<String, Boolean> batchGetDriverStatus(Set<String> licenseIds) {
        if (CollUtil.isEmpty(licenseIds)) {
            return Collections.emptyMap();
        }
        List<AdlDriverDO> drivers = adlDriverService.getAdlDriversByLicenseNos(new ArrayList<>(licenseIds));
        Set<String> existLicenseIds = drivers.stream()
                .map(AdlDriverDO::getLicenseNo)
                .collect(Collectors.toSet());

        Map<String, Boolean> statusMap = new HashMap<>();
        licenseIds.forEach(id -> statusMap.put(id, existLicenseIds.contains(id)));
        return statusMap;
    }

    /**
     * 批量查询车辆状态
     */
    private Map<String, Boolean> batchGetVehicleStatus(Set<String> vehicleNos) {
        if (CollUtil.isEmpty(vehicleNos)) {
            return Collections.emptyMap();
        }
        List<AdlVehicleDO> vehicles = adlVehicleService.getAdlVehiclesByPlateNos(new ArrayList<>(vehicleNos));
        Set<String> existVehicleNos = vehicles.stream()
                .map(AdlVehicleDO::getPlateNo)
                .collect(Collectors.toSet());

        Map<String, Boolean> statusMap = new HashMap<>();
        vehicleNos.forEach(no -> statusMap.put(no, existVehicleNos.contains(no)));
        return statusMap;
    }

    /**
     * 根据请求参数查询 operate_depart 列表
     */
    private List<OperateDepartDO> queryDepartListByReqVO(OperatePayPageReqVO reqVO) {
        return operateDepartService.selectDepartsByConditions(reqVO);
    }

    /**
     * 批量查询驾驶员资质状态
     * @param licenseNos 驾驶证号集合
     * @return 驾驶证号 -> 是否有资质的映射
     */
    private Map<String, Boolean> batchGetDriverQualification(Set<String> licenseNos) {
        if (CollUtil.isEmpty(licenseNos)) {
            return Collections.emptyMap();
        }

        // 批量查询驾驶员资质
        List<DriverCompareLicenseDO> driverList =
                driverCompareLicenseMapper.selectByLicenseNos(new ArrayList<>(licenseNos));

        // 构建 Map 缓存
        Map<String, Boolean> qualificationMap = new HashMap<>();
        for (DriverCompareLicenseDO driver : driverList) {
            qualificationMap.put(
                    driver.getLicenseNo(),
                    driver.getHasQualification() != null && driver.getHasQualification()
            );
        }

        // 对于未查询到的 licenseNo，默认为 false
        licenseNos.forEach(licenseNo -> qualificationMap.putIfAbsent(licenseNo, false));

        return qualificationMap;
    }

    /**
     * 批量查询车辆资质状态
     * @param vehicleNos 车牌号集合
     * @return 车牌号 -> 是否有资质的映射
     */
    private Map<String, Boolean> batchGetVehicleQualification(Set<String> vehicleNos) {
        if (CollUtil.isEmpty(vehicleNos)) {
            return Collections.emptyMap();
        }

        // 批量查询车辆资质
        List<VehicleCompareNoDO> vehicleList =
                vehicleCompareNoMapper.selectByVehicleNos(new ArrayList<>(vehicleNos));

        // 构建 Map 缓存
        Map<String, Boolean> qualificationMap = new HashMap<>();
        for (VehicleCompareNoDO vehicle : vehicleList) {
            qualificationMap.put(
                    vehicle.getVehicleNo(),
                    vehicle.getHasQualification() != null && vehicle.getHasQualification()
            );
        }

        // 对于未查询到的 vehicleNo，默认为 false
        vehicleNos.forEach(vehicleNo -> qualificationMap.putIfAbsent(vehicleNo, false));

        return qualificationMap;
    }

}

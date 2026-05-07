package top.rangming.nrv.module.nrv.admin.service.operate;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.DriverInfoDetailRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperateDepartVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.UnifiedOrderRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.ProgressPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.driver.AdlDriverDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateArriveDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperatePayDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCancelDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderCreateDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.order.OrderMatchDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.position.PositionVehicleDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
        PageResult<OperateDepartDO> operateDepartDOPageResult;
        if (reqVO.getCurrent() != null) { // 如果是查询正在进行中的订单列表，已上车没下车
            operateDepartDOPageResult = operateDepartService.pageByOperatePayReqVOCurrent(reqVO);
        } else {
            // 出发分页
            operateDepartDOPageResult = operateDepartService.pageByOperatePayReqVO(reqVO);
        }
        List<OperateDepartDO> departDOS = operateDepartDOPageResult.getList();

        List<OperatePayRespVO> operatePayRespVOS = departDOS.stream().map(departDO -> {

            OperatePayDO operatePayDO = getOperatePayByOrderId(departDO.getOrderId());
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

            if (!StrUtil.isEmpty(vehicleNo)) {
                PositionVehicleDO positionVehicleDO = positionVehicleService.getPositionByVehicleNo(vehicleNo);
                if (positionVehicleDO != null && positionVehicleDO.getPosition() != null) {
                    operatePayRespVO.setPosition(positionVehicleDO.getPosition());
                }
            }
            return operatePayRespVO;
        }).collect(Collectors.toList());

        PageResult<OperatePayRespVO> operatePayRespVOPageResult = new PageResult<>();
        operatePayRespVOPageResult.setList(operatePayRespVOS);
        operatePayRespVOPageResult.setTotal(operateDepartDOPageResult.getTotal());
        return operatePayRespVOPageResult;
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
}

package top.rangming.nrv.module.nrv.admin.dal.mysql.operate;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.controller.admin.operate.vo.OperatePayPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.operate.OperateDepartDO;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Mapper
@DS("nrvsp")
public interface OperateDepartMapper extends BaseMapperX<OperateDepartDO> {

    default PageResult<OperateDepartDO> selectPage(OperatePayPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OperateDepartDO>()
                .leIfPresent(OperateDepartDO::getId, reqVO.getId())
                .eqIfPresent(OperateDepartDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(OperateDepartDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(OperateDepartDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(OperateDepartDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(OperateDepartDO::getAddress, reqVO.getOnArea())
                .betweenIfPresent(OperateDepartDO::getDepTime,
                        reqVO.getStartTime() != null ? reqVO.getStartTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) : null,
                        reqVO.getEndTime() != null ? reqVO.getEndTime().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) : null)
                .orderByDesc(OperateDepartDO::getDepTime)
        );
    }

    @TenantIgnore
    default PageResult<OperateDepartDO> selectCurrentOrders(OperatePayPageReqVO reqVO) {
        // 简化时区转换
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
        LocalDateTime fifteenMinutesAgo = now.minusMinutes(15);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        Long startTime = Long.parseLong(fifteenMinutesAgo.format(formatter));
        Long endTime = Long.parseLong(now.format(formatter));

        // 使用 JOIN 代替 EXISTS 子查询
        LambdaQueryWrapperX<OperateDepartDO> wrapper = (LambdaQueryWrapperX<OperateDepartDO>) new LambdaQueryWrapperX<OperateDepartDO>()
                .between(OperateDepartDO::getDepTime, startTime, endTime)
                .apply("EXISTS (SELECT 1 FROM order_progress p " +
                        "WHERE p.order_id = operate_depart.order_id " +
                        "AND p.is_operate_depart = 1 " +
                        "AND p.is_operate_arrive = 0)")
                .orderByDesc(OperateDepartDO::getDepTime);

        // 调整合理的分页大小
        reqVO.setPageSize(10000); // 限制最大1000条

        return selectPage(reqVO, wrapper);
    }

    @Select(
            "SELECT d.id, " +
                    "d.company_id, " +
                    "d.order_id, " +
                    "d.license_id, " +
                    "d.fare_type, " +
                    "d.vehicle_no, " +
                    "d.dep_longitude, " +
                    "d.dep_latitude, " +
                    "d.encrypt, " +
                    "d.dep_time, " +
                    "d.wait_mile, " +
                    "d.wait_time, " +
                    "d.reserved, " +
                    "d.insert_time, " +
                    "p.on_area AS address " +
                    "FROM operate_depart d " +
                    "INNER JOIN operate_pay p ON d.order_id = p.order_id " +
                    "WHERE d.insert_time >= #{startTime} " +
                    "AND d.insert_time <= #{endTime}"
    )
    List<OperateDepartDO> selectListByInsertTime(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 根据条件查询 operate_depart 列表
     * 支持根据 companyId、licenseId、vehicleNo 进行查询
     */
    default List<OperateDepartDO> selectDepartsByConditions(OperatePayPageReqVO reqVO) {
        LambdaQueryWrapperX<OperateDepartDO> wrapper = (LambdaQueryWrapperX<OperateDepartDO>) new LambdaQueryWrapperX<OperateDepartDO>()
                .eqIfPresent(OperateDepartDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(OperateDepartDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(OperateDepartDO::getVehicleNo, reqVO.getVehicleNo())
                .orderByAsc(OperateDepartDO::getDepTime);

        // 处理时间范围查询
        if (reqVO.getStartTime() != null && reqVO.getEndTime() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            Long startTime = Long.parseLong(reqVO.getStartTime().format(formatter));
            Long endTime = Long.parseLong(reqVO.getEndTime().format(formatter));
            wrapper.between(OperateDepartDO::getDepTime, startTime, endTime);
        }

        return selectList(wrapper);
    }

    String getLicenseIdByPlateNo(String plateNo);
}

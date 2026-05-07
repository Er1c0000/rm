package top.rangming.nrv.module.nrv.admin.dal.mysql.contrast;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Insert;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareResultDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;

/**
 * 车辆信息比对结果 Mapper
 *
 * @author adminRm01
 */
@DS("nrvgs")
@Mapper
public interface VehicleCompareResultMapper extends BaseMapperX<VehicleCompareResultDO> {

    default PageResult<VehicleCompareResultDO> selectPage(VehicleCompareResultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VehicleCompareResultDO>()
                .eqIfPresent(VehicleCompareResultDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(VehicleCompareResultDO::getDepartId, reqVO.getDepartId())
                .eqIfPresent(VehicleCompareResultDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(VehicleCompareResultDO::getArea, reqVO.getArea())
                .eqIfPresent(VehicleCompareResultDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(VehicleCompareResultDO::getDiffDetail, reqVO.getDiffDetail())
                .eqIfPresent(VehicleCompareResultDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VehicleCompareResultDO::getId));
    }

    @Insert("INSERT INTO rm_gs_nrv171.nrv_vehicle_compare_result "
            + "(vehicle_no, depart_id, order_id, result_code, diff_detail, creator, updater, area) "
            + "VALUES (#{vehicleNo}, #{departId}, #{orderId}, #{resultCode}, #{diffDetail}, #{creator}, #{updater}, #{area}) "
            + "ON DUPLICATE KEY UPDATE "
            + "vehicle_no = VALUES(vehicle_no), "
            + "depart_id = VALUES(depart_id), "
            + "result_code = VALUES(result_code), "
            + "diff_detail = VALUES(diff_detail), "
            + "updater = VALUES(updater), "
            + "update_time = CURRENT_TIMESTAMP, "
            + "area = VALUES(area)")
    Long insertOrUpdateResult(VehicleCompareResultDO vehicleCompareResult);

}
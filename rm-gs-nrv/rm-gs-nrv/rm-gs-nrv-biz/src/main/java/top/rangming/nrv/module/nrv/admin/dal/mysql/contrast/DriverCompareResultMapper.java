package top.rangming.nrv.module.nrv.admin.dal.mysql.contrast;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Insert;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareResultDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;

/**
 * 司机信息比对结果 Mapper
 *
 * @author adminRm01
 */
@DS("nrvgs")
@Mapper
public interface DriverCompareResultMapper extends BaseMapperX<DriverCompareResultDO> {

    default PageResult<DriverCompareResultDO> selectPage(DriverCompareResultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DriverCompareResultDO>()
                .eqIfPresent(DriverCompareResultDO::getLicenseNo, reqVO.getLicenseNo())
                .eqIfPresent(DriverCompareResultDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(DriverCompareResultDO::getArea, reqVO.getArea())
                .orderByDesc(DriverCompareResultDO::getId));
    }


    @Insert("INSERT INTO rm_gs_nrv171.nrv_driver_compare_result "
            + "(license_no, depart_id, order_id, result_code, diff_detail, creator, updater, area) "
            + "VALUES (#{licenseNo}, #{departId}, #{orderId}, #{resultCode}, #{diffDetail}, #{creator}, #{updater}, #{area}) "
            + "ON DUPLICATE KEY UPDATE "
            + "license_no = VALUES(license_no), "
            + "depart_id = VALUES(depart_id), "
            + "result_code = VALUES(result_code), "
            + "diff_detail = VALUES(diff_detail), "
            + "updater = VALUES(updater), "
            + "update_time = CURRENT_TIMESTAMP, "
            + "area = VALUES(area)")
    Long insertOrUpdateResult(DriverCompareResultDO driverCompareResultDO);
}
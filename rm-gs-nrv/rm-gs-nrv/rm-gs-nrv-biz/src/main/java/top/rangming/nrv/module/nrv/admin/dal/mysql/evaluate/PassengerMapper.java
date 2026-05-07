package top.rangming.nrv.module.nrv.admin.dal.mysql.evaluate;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.date.LocalDateTimeUtils;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.evaluate.vo.PassengerPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.evaluate.PassengerDO;

/**
 * 乘客评价信息 Mapper
 *
 * @author rena
 */
@Mapper
@DS("nrvsp")
public interface PassengerMapper extends BaseMapperX<PassengerDO> {

    default PageResult<PassengerDO> selectPage(PassengerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PassengerDO>()
                .eqIfPresent(PassengerDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(PassengerDO::getOrderId, reqVO.getOrderId())
                .betweenIfPresent(PassengerDO::getEvaluateTime, LocalDateTimeUtils.localDateTimeToLong(reqVO.getEvaluateTime()))
                .eqIfPresent(PassengerDO::getServiceScore, reqVO.getServiceScore())
                .eqIfPresent(PassengerDO::getDriverScore, reqVO.getDriverScore())
                .eqIfPresent(PassengerDO::getVehicleScore, reqVO.getVehicleScore())
                .eqIfPresent(PassengerDO::getDetail, reqVO.getDetail())
                .eqIfPresent(PassengerDO::getReserved, reqVO.getReserved())
                .eqIfPresent(PassengerDO::getInsertTime, reqVO.getInsertTime())
                .eqIfPresent(PassengerDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(PassengerDO::getOnArea, reqVO.getOnArea())
                .eqIfPresent(PassengerDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(PassengerDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(PassengerDO::getVehicleNo, reqVO.getVehicleNo())
                .orderByDesc(PassengerDO::getId));
    }

}
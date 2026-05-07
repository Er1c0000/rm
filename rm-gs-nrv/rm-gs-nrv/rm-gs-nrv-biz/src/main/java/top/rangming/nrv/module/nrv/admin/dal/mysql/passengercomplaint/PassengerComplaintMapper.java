package top.rangming.nrv.module.nrv.admin.dal.mysql.passengercomplaint;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.date.LocalDateTimeUtils;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.passengercomplaint.vo.PassengerComplaintPageReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.passengercomplaint.PassengerComplaintDO;

/**
 * 乘客投诉信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface PassengerComplaintMapper extends BaseMapperX<PassengerComplaintDO> {

    default PageResult<PassengerComplaintDO> selectPage(PassengerComplaintPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PassengerComplaintDO>()
                .eqIfPresent(PassengerComplaintDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(PassengerComplaintDO::getOrderId, reqVO.getOrderId())
                .betweenIfPresent(PassengerComplaintDO::getComplaintTime, LocalDateTimeUtils.localDateTimeToLong(reqVO.getComplaintTime())  )
                .eqIfPresent(PassengerComplaintDO::getDetail, reqVO.getDetail())
                .eqIfPresent(PassengerComplaintDO::getResult, reqVO.getResult())
                .eqIfPresent(PassengerComplaintDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PassengerComplaintDO::getWay, reqVO.getWay())
                .eqIfPresent(PassengerComplaintDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(PassengerComplaintDO::getReserved, reqVO.getReserved())
                .eqIfPresent(PassengerComplaintDO::getInsertTime, reqVO.getInsertTime())
                .eqIfPresent(PassengerComplaintDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(PassengerComplaintDO::getOnArea, reqVO.getOnArea())
                .eqIfPresent(PassengerComplaintDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(PassengerComplaintDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(PassengerComplaintDO::getVehicleNo, reqVO.getVehicleNo())
                .orderByDesc(PassengerComplaintDO::getId));
    }

}
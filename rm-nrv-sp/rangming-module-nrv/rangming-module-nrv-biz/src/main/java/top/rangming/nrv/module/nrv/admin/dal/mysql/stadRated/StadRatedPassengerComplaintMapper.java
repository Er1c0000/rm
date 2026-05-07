package top.rangming.nrv.module.nrv.admin.dal.mysql.stadRated;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadRated.StadRatedPassengerComplaintDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo.*;

/**
 * 乘客投诉信息 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadRatedPassengerComplaintMapper extends BaseMapperX<StadRatedPassengerComplaintDO> {

    default PageResult<StadRatedPassengerComplaintDO> selectPage(StadRatedPassengerComplaintPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadRatedPassengerComplaintDO>()
                .eqIfPresent(StadRatedPassengerComplaintDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadRatedPassengerComplaintDO::getOrderId, reqVO.getOrderId())
                .betweenIfPresent(StadRatedPassengerComplaintDO::getComplaintTime, reqVO.getComplaintTime())
                .eqIfPresent(StadRatedPassengerComplaintDO::getDetail, reqVO.getDetail())
                .eqIfPresent(StadRatedPassengerComplaintDO::getResult, reqVO.getResult())
                .eqIfPresent(StadRatedPassengerComplaintDO::getStatus, reqVO.getStatus())
                .eqIfPresent(StadRatedPassengerComplaintDO::getWay, reqVO.getWay())
                .betweenIfPresent(StadRatedPassengerComplaintDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(StadRatedPassengerComplaintDO::getReserved, reqVO.getReserved())
                .betweenIfPresent(StadRatedPassengerComplaintDO::getInsertTime, reqVO.getInsertTime())
                .betweenIfPresent(StadRatedPassengerComplaintDO::getModifyTime, reqVO.getModifyTime())
                .eqIfPresent(StadRatedPassengerComplaintDO::getOnArea, reqVO.getOnArea())
                .likeIfPresent(StadRatedPassengerComplaintDO::getDriverName, reqVO.getDriverName())
                .eqIfPresent(StadRatedPassengerComplaintDO::getLicenseId, reqVO.getLicenseId())
                .likeIfPresent(StadRatedPassengerComplaintDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(StadRatedPassengerComplaintDO::getVehicleNo, reqVO.getVehicleNo())
                .eqIfPresent(StadRatedPassengerComplaintDO::getCertificateNo, reqVO.getCertificateNo())
                .eqIfPresent(StadRatedPassengerComplaintDO::getDriverPhone, reqVO.getDriverPhone())
                .orderByDesc(StadRatedPassengerComplaintDO::getId));
    }

}
package top.rangming.nrv.module.nrv.admin.dal.mysql.stadCompany;

import java.util.*;

import com.baomidou.dynamic.datasource.annotation.DS;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadCompany.StadCompanyServiceDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadCompany.vo.*;

/**
 * 企业营运数据 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadCompanyServiceMapper extends BaseMapperX<StadCompanyServiceDO> {

    default PageResult<StadCompanyServiceDO> selectPage(StadCompanyServicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadCompanyServiceDO>()
                .eqIfPresent(StadCompanyServiceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(StadCompanyServiceDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadCompanyServiceDO::getPassengerId, reqVO.getPassengerId())
                .eqIfPresent(StadCompanyServiceDO::getDriverId, reqVO.getDriverId())
                .eqIfPresent(StadCompanyServiceDO::getDeparture, reqVO.getDeparture())
                .eqIfPresent(StadCompanyServiceDO::getDestination, reqVO.getDestination())
                .betweenIfPresent(StadCompanyServiceDO::getOrderTime, reqVO.getOrderTime())
                .betweenIfPresent(StadCompanyServiceDO::getPayTime, reqVO.getPayTime())
                .eqIfPresent(StadCompanyServiceDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadCompanyServiceDO::getReserved, reqVO.getReserved())
                .eqIfPresent(StadCompanyServiceDO::getReserved2, reqVO.getReserved2())
                .orderByDesc(StadCompanyServiceDO::getId));
    }

}
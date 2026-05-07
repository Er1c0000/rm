package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadBaseDriverInfoDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo.*;

import java.util.List;

/**
 * 平台驾驶员统计分析月 Mapper
 *
 * @author adminRm01
 */
@Mapper
@DS("nrvsp")
public interface StadBaseDriverInfoMapper extends BaseMapperX<StadBaseDriverInfoDO> {

    default PageResult<StadBaseDriverInfoDO> selectPage(StadBaseDriverInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadBaseDriverInfoDO>()
                .betweenIfPresent(StadBaseDriverInfoDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadBaseDriverInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadBaseDriverInfoDO::getType, reqVO.getType())
                .eqIfPresent(StadBaseDriverInfoDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadBaseDriverInfoDO::getAge1824Count, reqVO.getAge1824Count())
                .eqIfPresent(StadBaseDriverInfoDO::getAge2534Count, reqVO.getAge2534Count())
                .eqIfPresent(StadBaseDriverInfoDO::getAge3544Count, reqVO.getAge3544Count())
                .eqIfPresent(StadBaseDriverInfoDO::getAge4554Count, reqVO.getAge4554Count())
                .eqIfPresent(StadBaseDriverInfoDO::getAge55Count, reqVO.getAge55Count())
                .eqIfPresent(StadBaseDriverInfoDO::getTaxiCount, reqVO.getTaxiCount())
                .eqIfPresent(StadBaseDriverInfoDO::getNoTaxiCount, reqVO.getNoTaxiCount())
                .eqIfPresent(StadBaseDriverInfoDO::getSexManCount, reqVO.getSexManCount())
                .eqIfPresent(StadBaseDriverInfoDO::getSexWomanCount, reqVO.getSexWomanCount())
                .eqIfPresent(StadBaseDriverInfoDO::getDriverCount, reqVO.getDriverCount())
//                .betweenIfPresent(StadBaseDriverInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadBaseDriverInfoDO::getId));
    }

    List<StadBaseDriverInfoDO> selectByTypeAndAddress(@Param("type") Integer type, @Param("address") String address);
}
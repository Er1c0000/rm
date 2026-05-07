package top.rangming.nrv.module.nrv.admin.dal.mysql.stad;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.nrv.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stad.StadBaseVehicleInfoDO;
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
public interface StadBaseVehicleInfoMapper extends BaseMapperX<StadBaseVehicleInfoDO> {

    default PageResult<StadBaseVehicleInfoDO> selectPage(StadBaseVehicleInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StadBaseVehicleInfoDO>()
                .betweenIfPresent(StadBaseVehicleInfoDO::getShowDate, reqVO.getShowDate())
                .eqIfPresent(StadBaseVehicleInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(StadBaseVehicleInfoDO::getType, reqVO.getType())
                .eqIfPresent(StadBaseVehicleInfoDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(StadBaseVehicleInfoDO::getACount, reqVO.getACount())
                .eqIfPresent(StadBaseVehicleInfoDO::getECount, reqVO.getECount())
                .eqIfPresent(StadBaseVehicleInfoDO::getCCount, reqVO.getCCount())
                .eqIfPresent(StadBaseVehicleInfoDO::getOCount, reqVO.getOCount())
                .eqIfPresent(StadBaseVehicleInfoDO::getQCount, reqVO.getQCount())
                .eqIfPresent(StadBaseVehicleInfoDO::getFuelCount, reqVO.getFuelCount())
                .eqIfPresent(StadBaseVehicleInfoDO::getNewEnergyCount, reqVO.getNewEnergyCount())
                .eqIfPresent(StadBaseVehicleInfoDO::getAge0, reqVO.getAge0())
                .eqIfPresent(StadBaseVehicleInfoDO::getAge12, reqVO.getAge12())
                .eqIfPresent(StadBaseVehicleInfoDO::getAge23, reqVO.getAge23())
                .eqIfPresent(StadBaseVehicleInfoDO::getAge34, reqVO.getAge34())
                .eqIfPresent(StadBaseVehicleInfoDO::getAge4, reqVO.getAge4())
                .betweenIfPresent(StadBaseVehicleInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StadBaseVehicleInfoDO::getId));
    }

    List<StadBaseVehicleInfoDO> selectByTypeAndAddress(@Param("type") Integer type, @Param("address") String address);
}
package top.rangming.dt.module.dt.dal.mysql.regions;

import java.util.*;

import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.dt.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.dt.module.dt.dal.dataobject.car.CarDO;
import top.rangming.dt.module.dt.dal.dataobject.regions.RegionsDO;
import org.apache.ibatis.annotations.Mapper;
import top.rangming.dt.module.dt.controller.admin.regions.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 驾校教学区域 Mapper
 *
 * @author KB
 */
@Mapper
public interface RegionsMapper extends BaseMapperX<RegionsDO> {

    default PageResult<RegionsDO> selectPage(RegionsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RegionsDO>()
                .likeIfPresent(RegionsDO::getSchoolName, reqVO.getSchoolName())
                .likeIfPresent(RegionsDO::getRegionsName, reqVO.getRegionsName())
                .eqIfPresent(RegionsDO::getAddress, reqVO.getAddress())
                .eqIfPresent(RegionsDO::getCurvehnum, reqVO.getCurvehnum())
                .eqIfPresent(RegionsDO::getSiteType, reqVO.getSiteType())
                .eqIfPresent(RegionsDO::getRegionProperty, reqVO.getRegionProperty())
                .eqIfPresent(RegionsDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(RegionsDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(RegionsDO::getCreditcode, reqVO.getCreditcode())
                .orderByDesc(RegionsDO::getId));
    }


    /**
     * 校验指定驾校是否存在场地记录
     *
     * @param creditcode 驾校唯一标识
     * @return 存在返回1，否则返回0
     */
    @Select("SELECT COUNT(1) FROM dt_region WHERE creditcode = #{creditcode}")
    int countByCreditCode(@Param("creditcode") String creditcode);

    /**
     * 查询指定驾校的场地记录
     *
     * @param creditcode 驾校唯一标识
     * @return 场地记录，无则返回null
     */
    @Select("SELECT id, creditcode, album, create_time, update_time FROM dt_region WHERE creditcode = #{creditcode} LIMIT 1")
    RegionsDO selectByCreditCode(@Param("creditcode") String creditcode);

    /**
     * 更新场地图片列表（JSON格式）
     *
     * @param creditcode 驾校唯一标识
     * @param photos 图片URL列表（JSON字符串）
     * @return 影响行数（1表示成功）
     */
    @Update("UPDATE dt_region SET album = #{photos}, update_time = NOW() WHERE creditcode = #{creditcode}")
    int updatePhotosByCreditCode(
            @Param("creditcode") String creditcode,
            @Param("photos") String photos);


}
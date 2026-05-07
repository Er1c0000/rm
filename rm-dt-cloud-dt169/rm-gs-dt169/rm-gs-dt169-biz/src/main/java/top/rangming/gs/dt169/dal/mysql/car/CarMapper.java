package top.rangming.gs.dt169.dal.mysql.car;



import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.car.vo.CarPageReqVO;
import top.rangming.gs.dt169.dal.dataobject.car.CarDO;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 车辆信息 Mapper
 *
 * @author KB
 */
@Mapper
public interface CarMapper extends BaseMapperX<CarDO> {

    default PageResult<CarDO> selectPage(CarPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarDO>()
                .eqIfPresent(CarDO::getCarnum, reqVO.getCarnum())
                .likeIfPresent(CarDO::getSchoolName, reqVO.getSchoolName())
                .eqIfPresent(CarDO::getLicnum, reqVO.getLicnum())
                .eqIfPresent(CarDO::getPerdritype, reqVO.getPerdritype())
                .eqIfPresent(CarDO::getSyncStatus, reqVO.getSyncStatus())
                .eqIfPresent(CarDO::getCheckStatus, reqVO.getCheckStatus())
                .eqIfPresent(CarDO::getBlackStatus, reqVO.getBlackStatus())
//                .eqIfPresent(CarDO::getDeleted, reqVO.getDeleted())
                .eqIfPresent(CarDO::getBusistatus, reqVO.getBusistatus())
                .eqIfPresent(CarDO::getCarStatus, reqVO.getCarStatus())
//                .eqIfPresent(CarDO::getCreditcode, reqVO.getCreditcode())
                .orderByDesc(CarDO::getId));
    }

    @Update("update dt_car set sync_status = #{syncStatus} where id = #{id}")
    void updateCar_Register(@Param("id") Integer id,
                               @Param("syncStatus") Integer syncStatus);


    /**
     * 校验指定驾校下是否存在该车辆
     *
     * @param creditcode 驾校唯一标识
     * @param licnum 车牌号（对应图片文件名，不含扩展名）
     * @return 存在返回1，否则返回0
     */
    @Select("SELECT COUNT(1) FROM dt_car WHERE creditcode = #{creditcode} AND licnum = #{licnum}")
    int countByCreditCodeAndLicensePlate(

            @Param("creditcode") String creditcode,
            @Param("licnum") String licnum);

    /**
     * 更新车辆图片URL
     *
     * @param creditcode 驾校唯一标识
     * @param licnum 车牌号
     * @param photo 图片URL
     * @return 影响行数（1表示成功）
     */
    @Update("UPDATE dt_car SET photo = #{photo}, update_time = NOW() WHERE creditcode = #{creditcode} AND licnum = #{licnum}")
    int updatePhotoByCreditCodeAndLicensePlate(
            @Param("creditcode") String creditcode,
            @Param("licnum") String licnum,
            @Param("photo") String photo);




}
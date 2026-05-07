package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.CarDistrictVo;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 车辆信息Mapper接口
 *
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtCarMapper extends BaseMapper<DtCar> {
    /**
     * 查询车辆信息
     *
     * @param id 车辆信息主键
     * @return 车辆信息
     */
    DtCar selectDtCarById(Integer id);

    /**
     * 查询车辆信息列表
     *
     * @param dtCar 车辆信息
     * @return 车辆信息集合
     */
    List<DtCar> selectDtCarList(DtCar dtCar);

    /**
     * 新增车辆信息
     *
     * @param dtCar 车辆信息
     * @return 结果
     */
    int insertDtCar(DtCar dtCar);

    /**
     * 修改车辆信息
     *
     * @param dtCar 车辆信息
     * @return 结果
     */
    int updateDtCar(DtCar dtCar);

    /**
     * 删除车辆信息
     *
     * @param id 车辆信息主键
     * @return 结果
     */
    int deleteDtCarById(Integer id);

    /**
     * 批量删除车辆信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDtCarByIds(String[] ids);

    DtCar queryByLicnum(@Param("inscode") String inscode, @Param("licnum") String licnum);

    DtCar selectByLicnum(@Param("licnum") String licnum);

    DtCar queryByCarnumm(@Param("carnum") String carnum);

    int changeBusistatus(DtCar dtCar);

    int calCarCnt(List<Long> jurids,List<Long> schoolids);

    /**
     * 查询区域教练
     *
     */
    List<CarDistrictVo> queryCarByDistrict(List<Long> jurids,List<Long> schoolids);


    /**
     * 查询在线车辆数量
     * @param minute
     * @return
     */
    Long getCarOnlineCnt(Integer minute);

    List<DtCar> getCarOnlineList(Integer minute);

    List<DtCar> getCarNotOnlineList(Integer minute);

    /**
     * 查询培训车辆数量
     * @param minute
     * @return
     */
    Long getCarPxOnlineCnt(Integer minute);



    /**
     * 查询今日审核
     *
     */
    Long queryCarCheckByDistrict(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询未审核
     *
     */
    Long queryCarUnCheckByDistrict(List<Long> jurids, List<Long> schoolids);


}

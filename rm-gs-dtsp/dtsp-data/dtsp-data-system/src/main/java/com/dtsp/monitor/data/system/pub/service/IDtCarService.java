package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.domain.DtCar;

import java.util.List;

/**
 * 车辆信息Service接口
 *
 * @author sh
 * @date 2024-06-24
 */
public interface IDtCarService extends IService<DtCar> {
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
     * 批量删除车辆信息
     *
     * @param ids 需要删除的车辆信息主键集合
     * @return 结果
     */
    int deleteDtCarByIds(String ids);

    /**
     * 删除车辆信息信息
     *
     * @param id 车辆信息主键
     * @return 结果
     */
    int deleteDtCarById(Integer id);

    DtCar queryByLicnum(String inscode, String licnum);

    DtCar selectByLicnum(String licnum);


    DtCar queryByCarnumm(String carnum);

    int changeBusistatus(DtCar dtCar);


    /**
     * 根据车牌号码更新车辆位置
     * @param plateNo   车牌号
     * @param location  位置
     */
    void updateCarStatus(String plateNo, String location, boolean boo);

    /**
     * 统计培训机构数量
     *
     */
    int calCarCnt(List<Long> jurids,List<Long> schoolids);
    /**
     * 统计区域车辆数量
     *
     * @return 结果
     */
    List<RealCntVo> calCarCntByDistrict();

    /**
     * 查询在线车辆数量
     * @return
     */
    Long getCarOnlineCnt();

    List<DtCar> getCarOnlineList();

    List<DtCar> getCarNotOnlineList();
    /**
     * 查询培训车辆数量
     * @return
     */
    Long getCarPxOnlineCnt();

    /**
     * 统计待审核/今日审核数据
     *
     * @return 结果
     */
    CheckTotalVo checkTotalByDistrict();
}

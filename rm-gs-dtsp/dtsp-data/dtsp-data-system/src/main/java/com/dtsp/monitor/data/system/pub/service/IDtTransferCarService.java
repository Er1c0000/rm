package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCar;

import java.util.List;

public interface IDtTransferCarService extends IService<DtTransferCar> {
    /**
     * 查询车辆转入信息
     *
     * @param id 车辆转入信息主键
     * @return 车辆转入信息
     */
    DtTransferCar selectDtTransferCarById(Long id);

    /**
     * 查询车辆转入信息列表
     *
     * @param dtTransferCar 车辆转入信息
     * @return 车辆转入信息集合
     */
    List<DtTransferCar> selectDtTransferCarList(DtTransferCar dtTransferCar);

    /**
     * 新增车辆转入信息
     *
     * @param dtTransferCar 车辆转入信息
     * @return 结果
     */
    int insertDtTransferCar(DtTransferCar dtTransferCar);

    /**
     * 修改车辆转入信息
     *
     * @param dtTransferCar 车辆转入信息
     * @return 结果
     */
    int updateDtTransferCar(DtTransferCar dtTransferCar);

    /**
     * 批量删除车辆转入信息
     *
     * @param ids 需要删除的车辆转入信息主键集合
     * @return 结果
     */
    int deleteDtTransferCarByIds(String ids);

    /**
     * 删除车辆转入信息信息
     *
     * @param id 车辆转入信息主键
     * @return 结果
     */
    int deleteDtTransferCarById(Long id);
}

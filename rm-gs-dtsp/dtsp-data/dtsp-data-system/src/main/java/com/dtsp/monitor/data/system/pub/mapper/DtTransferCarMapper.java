package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCar;

import java.util.List;

public interface DtTransferCarMapper extends BaseMapper<DtTransferCar>
{
    /**
     * 查询车辆转入信息
     *
     * @param id 车辆转入信息主键
     * @return 车辆转入信息
     */
    public DtTransferCar selectDtTransferCarById(Long id);

    /**
     * 查询车辆转入信息列表
     *
     * @param dtTransferCar 车辆转入信息
     * @return 车辆转入信息集合
     */
    public List<DtTransferCar> selectDtTransferCarList(DtTransferCar dtTransferCar);

    /**
     * 新增车辆转入信息
     *
     * @param dtTransferCar 车辆转入信息
     * @return 结果
     */
    public int insertDtTransferCar(DtTransferCar dtTransferCar);

    /**
     * 修改车辆转入信息
     *
     * @param dtTransferCar 车辆转入信息
     * @return 结果
     */
    public int updateDtTransferCar(DtTransferCar dtTransferCar);

    /**
     * 删除车辆转入信息
     *
     * @param id 车辆转入信息主键
     * @return 结果
     */
    public int deleteDtTransferCarById(Long id);

    /**
     * 批量删除车辆转入信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtTransferCarByIds(String[] ids);
}

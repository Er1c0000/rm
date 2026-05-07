package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtTransferCar;
import com.dtsp.monitor.data.system.pub.mapper.DtTransferCarMapper;
import com.dtsp.monitor.data.system.pub.service.IDtTransferCarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DtTransferCarServiceImpl extends ServiceImpl<DtTransferCarMapper, DtTransferCar> implements IDtTransferCarService {
    @Autowired
    private DtTransferCarMapper dtTransferCarMapper;

    /**
     * 查询车辆转入信息
     *
     * @param id 车辆转入信息主键
     * @return 车辆转入信息
     */
    @Override
    public DtTransferCar selectDtTransferCarById(Long id) {
        return dtTransferCarMapper.selectDtTransferCarById(id);
    }

    /**
     * 查询车辆转入信息列表
     *
     * @param dtTransferCar 车辆转入信息
     * @return 车辆转入信息
     */
    @Override
    public List<DtTransferCar> selectDtTransferCarList(DtTransferCar dtTransferCar) {
        return dtTransferCarMapper.selectDtTransferCarList(dtTransferCar);
    }

    /**
     * 新增车辆转入信息
     *
     * @param dtTransferCar 车辆转入信息
     * @return 结果
     */
    @Override
    public int insertDtTransferCar(DtTransferCar dtTransferCar) {
        return dtTransferCarMapper.insertDtTransferCar(dtTransferCar);
    }

    /**
     * 修改车辆转入信息
     *
     * @param dtTransferCar 车辆转入信息
     * @return 结果
     */
    @Override
    public int updateDtTransferCar(DtTransferCar dtTransferCar) {
        return dtTransferCarMapper.updateDtTransferCar(dtTransferCar);
    }

    /**
     * 批量删除车辆转入信息
     *
     * @param ids 需要删除的车辆转入信息主键
     * @return 结果
     */
    @Override
    public int deleteDtTransferCarByIds(String ids) {
        return dtTransferCarMapper.deleteDtTransferCarByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除车辆转入信息信息
     *
     * @param id 车辆转入信息主键
     * @return 结果
     */
    @Override
    public int deleteDtTransferCarById(Long id) {
        return dtTransferCarMapper.deleteDtTransferCarById(id);
    }
}

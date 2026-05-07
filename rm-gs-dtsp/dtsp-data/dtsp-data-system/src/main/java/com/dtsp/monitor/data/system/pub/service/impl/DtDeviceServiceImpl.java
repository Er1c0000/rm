package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtCar;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;
import com.dtsp.monitor.data.system.pub.mapper.DtDeviceMapper;
import com.dtsp.monitor.data.system.pub.service.IDtCarService;
import com.dtsp.monitor.data.system.pub.service.IDtDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 计时终端Service业务层处理
 * 
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtDeviceServiceImpl extends ServiceImpl<DtDeviceMapper, DtDevice> implements IDtDeviceService
{
    @Autowired
    private DtDeviceMapper dtDeviceMapper;
    @Autowired
    private IDtCarService carService;

    /**
     * 查询计时终端
     * 
     * @param id 计时终端主键
     * @return 计时终端
     */
    @Override
    public DtDevice selectDtDeviceById(Long id)
    {
        return dtDeviceMapper.selectDtDeviceById(id);
    }

    /**
     * 查询计时终端列表
     * 
     * @param dtDevice 计时终端
     * @return 计时终端
     */
    @Override
    public List<DtDevice> selectDtDeviceList(DtDevice dtDevice)
    {
        return dtDeviceMapper.selectDtDeviceList(dtDevice);
    }

    /**
     * 新增计时终端
     * 
     * @param dtDevice 计时终端
     * @return 结果
     */
    @Override
    public int insertDtDevice(DtDevice dtDevice)
    {
        return dtDeviceMapper.insertDtDevice(dtDevice);
    }

    /**
     * 修改计时终端
     * 
     * @param dtDevice 计时终端
     * @return 结果
     */
    @Override
    public int updateDtDevice(DtDevice dtDevice)
    {
        return dtDeviceMapper.updateDtDevice(dtDevice);
    }

    /**
     * 批量删除计时终端
     * 
     * @param ids 需要删除的计时终端主键
     * @return 结果
     */
    @Override
    public int deleteDtDeviceByIds(String ids)
    {
        return dtDeviceMapper.deleteDtDeviceByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除计时终端信息
     * 
     * @param id 计时终端主键
     * @return 结果
     */
    @Override
    public int deleteDtDeviceById(Integer id)
    {
        return dtDeviceMapper.deleteDtDeviceById(id);
    }

    @Override
    public DtDevice queryByImei(String imei) {
        return null;
    }

    @Override
    public DtDevice queryByDevnum(String devnum) {
        return dtDeviceMapper.queryByDevnum(devnum);
    }

    @Override
    public DtDevice queryByDevnumCarnum(String devnum, String carnum) {
        return dtDeviceMapper.queryByDevnumCarnum(devnum,carnum);
    }

    /**
     * @Author liuchuanping
     * @Description //解除绑定
     * @Date 2024/07/22 16:56
     * @Param * @param null
     * @return * @return {@link null }
     **/
    @Override
    public int changeBindStatus(Integer id) {
        return dtDeviceMapper.changeBindStatus(id);
    }

    /**
     * @Author liuchuaning
     * @Description 计时终端解除备案
     * @Date 2024/07/23 11:02
     * @Param * @param null
     * @return * @return {@link null }
     **/
    @Override
    public int changeSyncStatuss(Integer id) {
        return dtDeviceMapper.changeSyncStatuss(id);
    }

    @Override
    public void updateCarStatus(String terminalNo, int isBehind, String location) {
        DtDevice device = new DtDevice();
        device.setDevnum(terminalNo);
        device.setBindStatus(1);
        device.setSyncStatus(2);
        QueryWrapper<DtDevice> query = new QueryWrapper<DtDevice>();
        query.setEntity(device);
        query.apply("deleted_at is null");
        DtDevice devices = this.getOne(query);
        if (devices != null && devices.getBindCarnum() != null) {
            this.carService.update(new LambdaUpdateWrapper<DtCar>()
                    .eq(DtCar::getCarnum, devices.getBindCarnum())
                    .set(DtCar::getLocation, location)
                    .set(DtCar::getIsBehind, isBehind));
        }
    }

    @Override
    public void updateCarStatus(String plateNo, String location, boolean boo) {
        if (plateNo != null) {
            this.carService.updateCarStatus(plateNo, location, boo);
        }

    }
}

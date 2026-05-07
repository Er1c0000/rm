package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtDevice;

import java.util.List;

/**
 * 计时终端Service接口
 * 
 * @author sh
 * @date 2024-06-24
 */
public interface IDtDeviceService extends IService<DtDevice>
{
    /**
     * 查询计时终端
     * 
     * @param id 计时终端主键
     * @return 计时终端
     */
    public DtDevice selectDtDeviceById(Long id);

    /**
     * 查询计时终端列表
     * 
     * @param dtDevice 计时终端
     * @return 计时终端集合
     */
    public List<DtDevice> selectDtDeviceList(DtDevice dtDevice);

    /**
     * 新增计时终端
     * 
     * @param dtDevice 计时终端
     * @return 结果
     */
    public int insertDtDevice(DtDevice dtDevice);

    /**
     * 修改计时终端
     * 
     * @param dtDevice 计时终端
     * @return 结果
     */
    public int updateDtDevice(DtDevice dtDevice);

    /**
     * 批量删除计时终端
     * 
     * @param ids 需要删除的计时终端主键集合
     * @return 结果
     */
    public int deleteDtDeviceByIds(String ids);

    /**
     * 删除计时终端信息
     * 
     * @param id 计时终端主键
     * @return 结果
     */
    public int deleteDtDeviceById(Integer id);
    /**
     * 根据终端IMEI号或设备MAC地址查询
     *
     * @param imei 终端IMEI号或设备MAC地址
     * @return 结果
     */
    DtDevice queryByImei(String imei);

    /**
     * 根据计时终端编号查询
     *
     * @param devnum 计时终端编号
     * @return 结果
     */
    DtDevice queryByDevnum(String devnum);
    /**
     * 查询车辆绑定的计时终端
     *
     * @param devnum 计时终端编号
     * @param carnum 车辆编号
     * @return 结果
     */
    DtDevice queryByDevnumCarnum(String devnum,String carnum);

    /**
     * @Author liuchuanping
     * @Description //解除绑定
     * @Date 2024/07/22 16:56
     * @Param * @param null
     * @return * @return {@link Integer id }
     **/
    int changeBindStatus(Integer id);

    /**
     * @Author liuchuaning
     * @Description 计时终端解除备案
     * @Date 2024/07/23 11:02
     * @Param * @param null
     * @return * @return {@link null }
     **/
    int changeSyncStatuss(Integer id);

    /**
     *  更新车辆位置
     * @param terminalNo
     * @param isBehind
     * @param location
     */
    public void updateCarStatus(String terminalNo, int isBehind, String location);

    /**
     * 更新车辆位置
     * @param plateNo
     * @param location
     */
    public void updateCarStatus(String plateNo, String location, boolean boo);


}

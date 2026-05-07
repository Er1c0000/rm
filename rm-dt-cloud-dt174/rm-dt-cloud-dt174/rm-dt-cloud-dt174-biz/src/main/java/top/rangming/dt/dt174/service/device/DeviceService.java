package top.rangming.dt.dt174.service.device;

import javax.validation.*;
import top.rangming.dt.dt174.controller.admin.device.vo.DevicePageReqVO;
import top.rangming.dt.dt174.controller.admin.device.vo.DeviceSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.device.DeviceDO;
import top.rangming.dt.framework.common.pojo.PageResult;

/**
 * 计时终端 Service 接口
 *
 * @author KB
 */
public interface DeviceService {

    /**
     * 创建计时终端
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDevice(@Valid DeviceSaveReqVO createReqVO);

    /**
     * 更新计时终端
     *
     * @param updateReqVO 更新信息
     */
    void updateDevice(@Valid DeviceSaveReqVO updateReqVO);

    /**
     * 删除计时终端
     *
     * @param id 编号
     */
    void deleteDevice(Integer id);

    /**
     * 获得计时终端
     *
     * @param id 编号
     * @return 计时终端
     */
    DeviceDO getDevice(Integer id);

    /**
     * 获得计时终端分页
     *
     * @param pageReqVO 分页查询
     * @return 计时终端分页
     */
    PageResult<DeviceDO> getDevicePage(DevicePageReqVO pageReqVO);

}
package top.rangming.nrv.module.nrv.admin.service.stadVehicle;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehDriverIllegalSumDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 非法驾驶员数和车辆数统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadVehDriverIllegalSumService {

    /**
     * 创建非法驾驶员数和车辆数统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadVehDriverIllegalSum(@Valid StadVehDriverIllegalSumSaveReqVO createReqVO);

    /**
     * 更新非法驾驶员数和车辆数统计
     *
     * @param updateReqVO 更新信息
     */
    void updateStadVehDriverIllegalSum(@Valid StadVehDriverIllegalSumSaveReqVO updateReqVO);

    /**
     * 删除非法驾驶员数和车辆数统计
     *
     * @param id 编号
     */
    void deleteStadVehDriverIllegalSum(Integer id);

    /**
     * 获得非法驾驶员数和车辆数统计
     *
     * @param id 编号
     * @return 非法驾驶员数和车辆数统计
     */
    StadVehDriverIllegalSumDO getStadVehDriverIllegalSum(Integer id);

    /**
     * 获得非法驾驶员数和车辆数统计分页
     *
     * @param pageReqVO 分页查询
     * @return 非法驾驶员数和车辆数统计分页
     */
    PageResult<StadVehDriverIllegalSumDO> getStadVehDriverIllegalSumPage(StadVehDriverIllegalSumPageReqVO pageReqVO);

}
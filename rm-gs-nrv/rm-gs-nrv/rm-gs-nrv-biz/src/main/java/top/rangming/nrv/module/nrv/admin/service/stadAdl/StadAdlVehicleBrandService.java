package top.rangming.nrv.module.nrv.admin.service.stadAdl;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlVehicleBrandDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 新增审批车辆品牌数量 Service 接口
 *
 * @author adminRm01
 */
public interface StadAdlVehicleBrandService {

    /**
     * 创建新增审批车辆品牌数量
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadAdlVehicleBrand(@Valid StadAdlVehicleBrandSaveReqVO createReqVO);

    /**
     * 更新新增审批车辆品牌数量
     *
     * @param updateReqVO 更新信息
     */
    void updateStadAdlVehicleBrand(@Valid StadAdlVehicleBrandSaveReqVO updateReqVO);

    /**
     * 删除新增审批车辆品牌数量
     *
     * @param id 编号
     */
    void deleteStadAdlVehicleBrand(Integer id);

    /**
     * 获得新增审批车辆品牌数量
     *
     * @param id 编号
     * @return 新增审批车辆品牌数量
     */
    StadAdlVehicleBrandDO getStadAdlVehicleBrand(Integer id);

    /**
     * 获得新增审批车辆品牌数量分页
     *
     * @param pageReqVO 分页查询
     * @return 新增审批车辆品牌数量分页
     */
    PageResult<StadAdlVehicleBrandDO> getStadAdlVehicleBrandPage(StadAdlVehicleBrandPageReqVO pageReqVO);

}
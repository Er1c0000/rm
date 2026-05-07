package top.rangming.nrv.module.nrv.admin.service.stadBase;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadBase.StadBaseVehicleBrandInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 平台车辆品牌统计分析月 Service 接口
 *
 * @author adminRm01
 */
public interface StadBaseVehicleBrandInfoService {

    /**
     * 创建平台车辆品牌统计分析月
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadBaseVehicleBrandInfo(@Valid StadBaseVehicleBrandInfoSaveReqVO createReqVO);

    /**
     * 更新平台车辆品牌统计分析月
     *
     * @param updateReqVO 更新信息
     */
    void updateStadBaseVehicleBrandInfo(@Valid StadBaseVehicleBrandInfoSaveReqVO updateReqVO);

    /**
     * 删除平台车辆品牌统计分析月
     *
     * @param id 编号
     */
    void deleteStadBaseVehicleBrandInfo(Integer id);

    /**
     * 获得平台车辆品牌统计分析月
     *
     * @param id 编号
     * @return 平台车辆品牌统计分析月
     */
    StadBaseVehicleBrandInfoDO getStadBaseVehicleBrandInfo(Integer id);

    /**
     * 获得平台车辆品牌统计分析月分页
     *
     * @param pageReqVO 分页查询
     * @return 平台车辆品牌统计分析月分页
     */
    PageResult<StadBaseVehicleBrandInfoDO> getStadBaseVehicleBrandInfoPage(StadBaseVehicleBrandInfoPageReqVO pageReqVO);

}
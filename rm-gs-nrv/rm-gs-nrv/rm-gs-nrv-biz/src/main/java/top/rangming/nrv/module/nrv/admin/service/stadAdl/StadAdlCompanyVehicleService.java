package top.rangming.nrv.module.nrv.admin.service.stadAdl;

import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlCompanyVehicleDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 平台许可车辆数汇总 Service 接口
 *
 * @author adminRm01
 */
public interface StadAdlCompanyVehicleService {

    /**
     * 创建平台许可车辆数汇总
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStadAdlCompanyVehicle(@Valid StadAdlCompanyVehicleSaveReqVO createReqVO);

    /**
     * 更新平台许可车辆数汇总
     *
     * @param updateReqVO 更新信息
     */
    void updateStadAdlCompanyVehicle(@Valid StadAdlCompanyVehicleSaveReqVO updateReqVO);

    /**
     * 删除平台许可车辆数汇总
     *
     * @param id 编号
     */
    void deleteStadAdlCompanyVehicle(Integer id);

    /**
     * 获得平台许可车辆数汇总
     *
     * @param id 编号
     * @return 平台许可车辆数汇总
     */
    StadAdlCompanyVehicleDO getStadAdlCompanyVehicle(Integer id);

    /**
     * 获得平台许可车辆数汇总分页
     *
     * @param pageReqVO 分页查询
     * @return 平台许可车辆数汇总分页
     */
    PageResult<StadAdlCompanyVehicleDO> getStadAdlCompanyVehiclePage(StadAdlCompanyVehiclePageReqVO pageReqVO);

}
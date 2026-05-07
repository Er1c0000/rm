package top.rangming.nrv.module.nrv.admin.service.info;

import java.util.*;
import javax.validation.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.VehicleInfoDO;
import top.rangming.nrv.framework.common.pojo.PageResult;

/**
 * 网约车车辆基本信息 Service 接口
 *
 * @author adminRm01
 */
public interface VehicleInfoService {

    /**
     * 创建网约车车辆基本信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVehicleInfo(@Valid VehicleInfoSaveReqVO createReqVO);

    /**
     * 更新网约车车辆基本信息
     *
     * @param updateReqVO 更新信息
     */
    void updateVehicleInfo(@Valid VehicleInfoSaveReqVO updateReqVO);

    /**
     * 删除网约车车辆基本信息
     *
     * @param id 编号
     */
    void deleteVehicleInfo(Long id);

    /**
     * 获得网约车车辆基本信息
     *
     * @param id 编号
     * @return 网约车车辆基本信息
     */
    VehicleInfoDO getVehicleInfo(Long id);

    /**
     * 获得网约车车辆基本信息分页
     *
     * @param pageReqVO 分页查询
     * @return 网约车车辆基本信息分页
     */
    PageResult<VehicleInfoDO> getVehicleInfoPage(VehicleInfoPageReqVO pageReqVO);

    DetailBaseVO getDB(String id, String no);
    List<DetailInsuranceVO> getDI(String id, String no);
    List<DetailMileVO> getDM(String id, String no);

}
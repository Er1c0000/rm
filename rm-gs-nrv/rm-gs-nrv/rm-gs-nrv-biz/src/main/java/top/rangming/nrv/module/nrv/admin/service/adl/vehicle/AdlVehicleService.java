package top.rangming.nrv.module.nrv.admin.service.adl.vehicle;

import java.io.IOException;
import java.util.*;
import javax.validation.*;
import top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.adl.vehicle.AdlVehicleDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 营运车辆信息 Service 接口
 *
 * @author adminRm01
 */
public interface AdlVehicleService {

    /**
     * 创建营运车辆信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAdlVehicle(@Valid AdlVehicleSaveReqVO createReqVO);

    /**
     * 更新营运车辆信息
     *
     * @param updateReqVO 更新信息
     */
    void updateAdlVehicle(@Valid AdlVehicleSaveReqVO updateReqVO);

    /**
     * 删除营运车辆信息
     *
     * @param id 编号
     */
    void deleteAdlVehicle(Long id);

    /**
     * 获得营运车辆信息
     *
     * @param id 编号
     * @return 营运车辆信息
     */
    AdlVehicleDO getAdlVehicle(Long id);

    /**
     * 获得营运车辆信息分页
     *
     * @param pageReqVO 分页查询
     * @return 营运车辆信息分页
     */
    PageResult<AdlVehicleDO> getAdlVehiclePage(AdlVehiclePageReqVO pageReqVO);

    Set<String> getVehicleNoListByStatus(Integer status);

    AdlVehicleDO getAdlVehicleByPlateNo(String plateNo);

    // 批量查询方法
    List<AdlVehicleDO> getAdlVehiclesByPlateNos(List<String> plateNos);

    String getVehicleQR(String id) throws IOException;

    Map<String, Long> getVehicleStats();

    String scanVehicelNo(String imageBase64);
}
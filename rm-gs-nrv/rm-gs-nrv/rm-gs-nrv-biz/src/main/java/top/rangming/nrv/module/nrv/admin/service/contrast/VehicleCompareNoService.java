package top.rangming.nrv.module.nrv.admin.service.contrast;

import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareNoDO;

import javax.validation.Valid;

/**
 * 车辆信息有无统计 Service 接口
 *
 * @author 让明开发
 */
public interface VehicleCompareNoService {

    /**
     * 创建车辆信息有无统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVehicleCompareNo(@Valid VehicleCompareNoSaveReqVO createReqVO);

    /**
     * 更新车辆信息有无统计
     *
     * @param updateReqVO 更新信息
     */
    void updateVehicleCompareNo(@Valid VehicleCompareNoSaveReqVO updateReqVO);

    /**
     * 删除车辆信息有无统计
     *
     * @param id 编号
     */
    void deleteVehicleCompareNo(Long id);

    /**
     * 获得车辆信息有无统计
     *
     * @param id 编号
     * @return 车辆信息有无统计
     */
    VehicleCompareNoDO getVehicleCompareNo(Long id);

    /**
     * 获得车辆信息有无统计分页
     *
     * @param pageReqVO 分页查询
     * @return 车辆信息有无统计分页
     */
    PageResult<VehicleCompareNoDO> getVehicleCompareNoPage(VehicleCompareNoPageReqVO pageReqVO);

    void createOrUpdateRecord(VehicleCompareNoSaveReqVO vehicleRecord);
}
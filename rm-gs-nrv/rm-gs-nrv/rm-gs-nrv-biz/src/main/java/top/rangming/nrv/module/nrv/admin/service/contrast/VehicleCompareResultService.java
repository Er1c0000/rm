package top.rangming.nrv.module.nrv.admin.service.contrast;

import javax.validation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareResultDO;
import top.rangming.nrv.framework.common.pojo.PageResult;

import java.util.List;
import java.util.Map;

/**
 * 车辆信息比对结果 Service 接口
 *
 * @author adminRm01
 */
public interface VehicleCompareResultService {

    /**
     * 创建车辆信息比对结果
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVehicleCompareResult(@Valid VehicleCompareResultSaveReqVO createReqVO);

    /**
     * 更新车辆信息比对结果
     *
     * @param updateReqVO 更新信息
     */
    void updateVehicleCompareResult(@Valid VehicleCompareResultSaveReqVO updateReqVO);

    /**
     * 删除车辆信息比对结果
     *
     * @param id 编号
     */
    void deleteVehicleCompareResult(Long id);

    /**
     * 获得车辆信息比对结果
     *
     * @param id 编号
     * @return 车辆信息比对结果
     */
    VehicleCompareResultDO getVehicleCompareResult(Long id) throws JsonProcessingException;

    VehicleCompareResultDO getVehicleCompareResultByNo(String vehicleId);
    /**
     * 获得车辆信息比对结果分页
     *
     * @param pageReqVO 分页查询
     * @return 车辆信息比对结果分页
     */
    PageResult<VehicleCompareResultDO> getVehicleCompareResultPage(VehicleCompareResultPageReqVO pageReqVO);


    List<VehicleCompareResultDO> listAdlMissing();


    List<Map<String, Object>> groupByAreaCount();

    Long createOrUpdateResult(VehicleCompareResultSaveReqVO createReqVO);

    List<Map<String, Object>> getWarning(String type);
}
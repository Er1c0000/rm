package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadBaseVehicleInfoRespVO;

/**
 * 平台驾驶员统计分析月 Service 接口
 *
 * @author adminRm01
 */
public interface StadBaseVehicleInfoService {

    /**
     * 获取车辆统计信息
     */
    StadBaseVehicleInfoRespVO getVehicleStatistics(Integer type, String address);

}
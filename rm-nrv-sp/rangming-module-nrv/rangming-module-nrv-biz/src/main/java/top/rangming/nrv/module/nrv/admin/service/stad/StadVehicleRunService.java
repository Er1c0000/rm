package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadVehicleRunRespVO;

/**
 * 车辆日营收情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadVehicleRunService {
    /**
     * 获得车辆日营收情况统计
     */
    StadVehicleRunRespVO getStadVehicleDayRevenue(String distractCodes, String companyId, Integer allowType, Integer dateType);

}

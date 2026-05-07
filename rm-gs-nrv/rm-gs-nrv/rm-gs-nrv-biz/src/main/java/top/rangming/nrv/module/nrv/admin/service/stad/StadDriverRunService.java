package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDriverRunRespVO;

/**
 * 驾驶员日营运情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadDriverRunService {

    /**
     * 获得车辆日营收情况统计
     */
    StadDriverRunRespVO getStadDriverDayRevenue(String distractCodes, String companyId, Integer allowType, Integer dateType);

}
package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadBaseDriverInfoRespVO;

/**
 * 平台驾驶员统计分析月 Service 接口
 *
 * @author adminRm01
 */
public interface StadBaseDriverInfoService {


    /**
     * 获取驾驶员统计信息
     */
    StadBaseDriverInfoRespVO getDriverStatistics(Integer type, String address);

}
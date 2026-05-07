package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadCompanyRunStatisticsRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;

import java.util.HashMap;
import java.util.List;

/**
 * 支付日表以天，域和企业为维度统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadOperatePayDayService {
    /**
     * 获取按日统计的图表数据
     */
    StadCompanyRunStatisticsRespVO getStadOperatePayDayStatistics(String distractCodes, String date);

    /**
     * 获取有订单企业列表
     */
    List<HashMap<String, String>> getStadCompanyWithOrder();

    List<StadDailyReportRespVO> getDailyReport(String distractCodes, String date);
}
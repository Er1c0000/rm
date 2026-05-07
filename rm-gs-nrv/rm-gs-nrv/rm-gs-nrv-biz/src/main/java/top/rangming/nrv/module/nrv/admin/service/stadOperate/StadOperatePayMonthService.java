package top.rangming.nrv.module.nrv.admin.service.stadOperate;

import java.util.*;
import javax.validation.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadCompanyRunStatisticsRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadDailyReportRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayMonthDO;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.PageParam;

/**
 * 城市支付订单月数据统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadOperatePayMonthService {

    /**
     * 获取按月统计的图表数据
     * @param distractCodes
     * @param month
     * @return
     */
    StadCompanyRunStatisticsRespVO getStadOperatePayDayStatistics(String distractCodes, String month);

    List<StadDailyReportRespVO> getMonthlyReport(String distractCodes, String date);

    List<StadDailyReportRespVO> getYearlyReport(String distractCodes, String date);
}
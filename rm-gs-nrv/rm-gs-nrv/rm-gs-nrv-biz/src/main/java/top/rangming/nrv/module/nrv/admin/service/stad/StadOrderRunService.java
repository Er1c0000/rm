package top.rangming.nrv.module.nrv.admin.service.stad;

import top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo.StadOrderRunRespVO;

import java.util.List;
import java.util.Map;

/**
 * 订单运营情况统计 Service 接口
 *
 * @author adminRm01
 */
public interface StadOrderRunService {

    /**
     * 获取订单运营情况统计
     *
     * @param distractCodes 行政区划代码
     * @param companyId 公司标识
     * @param allowType 许可类型
     * @param dateType 日期类型（1：按日，2：按月）
     * @return 订单运营情况统计结果
     */
    StadOrderRunRespVO getStadOrderRunData(String distractCodes, String companyId, Integer allowType, Integer dateType);

    /**
     * 获取企业日订单排名
     */
    List<Map<String, Object>> getStadOrderRunRank();
    /**
     * 获取24小时订单量
     */
    Map<String, Object> getStadOrderLastDay();

    /**
     * 获取30天订单量
     */
    Map<String, Object> getStadOrderLastMonth();

    Map<String, Object> getStadOrderLastWeek();
}

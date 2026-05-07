package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import lombok.Data;
import java.util.List;

@Data
    public class StadCompanyRunStatisticsRespVO {
    private List<String> xData;             // x轴数据(日期)
    private List<ChartData> factPriceData;  // 营收数据
    private List<ChartData> avgData;        // 平均数据
    private List<ChartData> orderData;      // 订单数据


    @Data
    public static class ChartData {
        private String name;        // 公司名称
        private String type;        // 图表类型(line)
        private List<String> data;  // 数据列表
    }
}


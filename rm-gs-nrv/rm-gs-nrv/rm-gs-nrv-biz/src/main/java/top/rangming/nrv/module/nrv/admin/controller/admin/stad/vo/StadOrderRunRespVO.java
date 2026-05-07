package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.*;

/**
 * 管理后台 - 订单运营情况统计 Response VO
 *
 * @author adminRm01
 */
@Data
@Schema(description = "管理后台 - 订单运营情况统计 Response VO")
public class StadOrderRunRespVO {

    @Schema(description = "X轴数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> xData;

    @Schema(description = "金额数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ChartData> factPriceData;

    @Schema(description = "里程数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ChartData> driveMileData;

    @Schema(description = "时间数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ChartData> driveTimeData;

    @Data
    @Schema(description = "图表数据")
    public static class ChartData {
        @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED)
        private String name;

        @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED)
        private String type;

        @Schema(description = "数据", requiredMode = Schema.RequiredMode.REQUIRED)
        private List<String> data;
    }
}

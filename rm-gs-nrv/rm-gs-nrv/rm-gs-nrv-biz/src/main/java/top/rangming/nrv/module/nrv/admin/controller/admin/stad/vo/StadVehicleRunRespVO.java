package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import com.alibaba.excel.annotation.*;

@Schema(description = "数据统计 - 车辆日营收情况统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadVehicleRunRespVO {

    @Schema(description = "X轴数据")
    private List<String> xData;

    @Schema(description = "金额数据")
    private List<ChartData> factPriceData;

    @Schema(description = "订单数据")
    private List<ChartData> orderData;

    @Schema(description = "里程数据")
    private List<ChartData> driveMileData;

    @Data
    public static class ChartData {
        @Schema(description = "名称")
        private String name;

        @Schema(description = "类型")
        private String type;

        @Schema(description = "数据")
        private List<String> data;
    }
}


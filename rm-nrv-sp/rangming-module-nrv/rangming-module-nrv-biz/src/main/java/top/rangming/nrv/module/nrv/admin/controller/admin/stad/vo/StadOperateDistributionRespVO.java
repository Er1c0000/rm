package top.rangming.nrv.module.nrv.admin.controller.admin.stad.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "运营分布数据 VO")
@Data
public class StadOperateDistributionRespVO {

    @Schema(description = "x轴名称")
    private String xName;

    @Schema(description = "y轴名称")
    private String yName;

    @Schema(description = "图例数据")
    private List<String> lDatas;

    @Schema(description = "x轴数据")
    private List<String> xDatas;

    @Schema(description = "y轴数据列表")
    private List<YData> yDatas;

    @Data
    @Schema(description = "y轴数据项")
    public static class YData {

        @Schema(description = "图表类型")
        private String type;

        @Schema(description = "数据项名称")
        private String name;

        @Schema(description = "数据值列表")
        private List<String> data;

        @Schema(description = "标签配置")
        private Label label;
    }

    @Data
    @Schema(description = "标签配置")
    public static class Label {

        @Schema(description = "是否显示")
        private Boolean show;

        @Schema(description = "标签位置")
        private String position;
    }
}

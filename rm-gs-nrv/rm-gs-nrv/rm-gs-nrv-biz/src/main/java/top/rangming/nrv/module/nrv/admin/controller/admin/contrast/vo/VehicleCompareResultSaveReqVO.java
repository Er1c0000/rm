package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 车辆信息比对结果新增/修改 Request VO")
@Data
@Builder
public class VehicleCompareResultSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26683")
    private Long id;

    @Schema(description = "车辆号牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车辆号牌不能为空")
    private String vehicleNo;

    @Schema(description = "出发 id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12821")
    @NotNull(message = "出发 id不能为空")
    private Long departId;

    @Schema(description = "订单标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "10529")
    @NotEmpty(message = "订单标识不能为空")
    private String orderId;

    @Schema(description = "比对结果（0 一致，1 不一致，2 基础数据缺失，3 ADL数据缺失）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "比对结果（0 一致，1 不一致，2 基础数据缺失，3 ADL数据缺失）不能为空")
    private Integer resultCode;

    @Schema(description = "差异详情，存字段和值，方便前端展示")
    private String diffDetail;

    private Integer area;

}
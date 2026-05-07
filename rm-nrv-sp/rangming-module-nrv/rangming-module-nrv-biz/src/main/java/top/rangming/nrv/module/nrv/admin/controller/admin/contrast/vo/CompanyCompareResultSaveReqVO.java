package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 公司信息比对结果新增/修改 Request VO")
@Data
@Builder
public class CompanyCompareResultSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12052")
    private Long id;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "27584")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "出发 id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27330")
    @NotNull(message = "出发 id不能为空")
    private Long departId;

    @Schema(description = "订单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "9398")
    @NotEmpty(message = "订单号不能为空")
    private String orderId;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失，3 动态缺失）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "比对结果（0 一致，1 不一致，2 静态缺失，3 动态缺失）不能为空")
    private Integer resultCode;

    @Schema(description = "差异详情，存字段和值，方便前端展示")
    private String diffDetail;

    @Schema(description = "地区码")
    private Integer area;

}
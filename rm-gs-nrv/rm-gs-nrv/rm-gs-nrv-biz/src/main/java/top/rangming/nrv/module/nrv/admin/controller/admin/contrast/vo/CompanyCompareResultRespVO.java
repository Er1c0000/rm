package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 公司信息比对结果 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyCompareResultRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12052")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "27584")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "出发 id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27330")
    @ExcelProperty("出发 id")
    private Long departId;

    @Schema(description = "订单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "9398")
    @ExcelProperty("订单号")
    private String orderId;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失，3 动态缺失）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("比对结果（0 一致，1 不一致，2 静态缺失，3 动态缺失）")
    private Integer resultCode;

    @Schema(description = "差异详情，存字段和值，方便前端展示")
    @ExcelProperty("差异详情，存字段和值，方便前端展示")
    private String diffDetail;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "地区码")
    @ExcelProperty("地区码")
    private Integer area;

}
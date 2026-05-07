package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 司机信息比对结果 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DriverCompareResultRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14032")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "驾驶证号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("驾驶证号")
    private String licenseNo;

    /**
     * 出发 id
     */
    private Long departId;
    /**
     * 订单号
     */
    private String orderId;

    @Schema(description = "比对结果（0 一致，1 不一致，2 部分缺失，3 异常）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("比对结果（0 一致，1 不一致，2 部分缺失，3 异常）")
    private Integer resultCode;

    @Schema(description = "差异详情，存字段和值，方便前端展示")
    @ExcelProperty("差异详情，存字段和值，方便前端展示")
    private String diffDetail;

    private Integer area;

}
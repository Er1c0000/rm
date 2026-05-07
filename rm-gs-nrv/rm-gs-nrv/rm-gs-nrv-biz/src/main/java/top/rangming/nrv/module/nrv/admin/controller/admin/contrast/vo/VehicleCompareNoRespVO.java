package top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 车辆信息有无统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class VehicleCompareNoRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13077")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车牌号")
    private String vehicleNo;

    @Schema(description = "比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））")
    private Integer resultCode;

    @Schema(description = "是否有资格证", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否有资格证")
    private Boolean hasQualification;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private String updateTimeStr;

}
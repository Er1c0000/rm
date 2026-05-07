package top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import com.alibaba.excel.annotation.*;
import top.rangming.nrv.framework.excel.core.annotations.DictFormat;
import top.rangming.nrv.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 营运车辆信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AdlVehicleRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7418")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "车辆号牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车辆号牌")
    private String plateNo;

    @Schema(description = "经营范围")
    @ExcelProperty(value = "经营范围", converter = DictConvert.class)
    @DictFormat("business_scope") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String businessScope;

    @Schema(description = "运输证字号")
    @ExcelProperty("运输证字号")
    private String transportCertNo;

    @Schema(description = "初次发证日期")
    @ExcelProperty("初次发证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstIssueDate;

    @Schema(description = "有效起始日期")
    @ExcelProperty("有效起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;

    @Schema(description = "有效截止日期")
    @ExcelProperty("有效截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    @Schema(description = "注册地行政区划代码")
    @ExcelProperty(value = "注册地行政区划代码", converter = DictConvert.class)
    @DictFormat("region_code") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer regionCode;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "状态（0正常 1停用）", converter = DictConvert.class)
    @DictFormat("common_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

}
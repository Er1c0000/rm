package top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import com.alibaba.excel.annotation.*;
import top.rangming.nrv.framework.excel.core.annotations.DictFormat;
import top.rangming.nrv.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 企业信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AdlCompanyRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6817")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("企业名称")
    private String name;

    @Schema(description = "法人代表姓名", example = "芋艿")
    @ExcelProperty("法人代表姓名")
    private String legalName;

    @Schema(description = "统一社会信用代码")
    @ExcelProperty("统一社会信用代码")
    private String uscc;

    @Schema(description = "注册地行政区划代码")
    @ExcelProperty(value = "注册地行政区划代码", converter = DictConvert.class)
    @DictFormat("region_code") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer regionCode;

    @Schema(description = "经营许可证号码")
    @ExcelProperty("经营许可证号码")
    private String licenseNo;

    @Schema(description = "许可证有效截止日期")
    @ExcelProperty("许可证有效截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    @Schema(description = "公司经营范围")
    @ExcelProperty(value = "公司经营范围", converter = DictConvert.class)
    @DictFormat("business_scope") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String businessScope;

}
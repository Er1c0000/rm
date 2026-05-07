package top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import top.rangming.nrv.framework.excel.core.annotations.DictFormat;
import top.rangming.nrv.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 驾驶员信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AdlDriverRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4543")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("姓名")
    private String name;

    @Schema(description = "身份证号", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456784198892856858")
    @ExcelProperty("身份证号")
    private String idcardNo;

    @Schema(description = "注册地行政区划代码")
    @ExcelProperty(value = "注册地行政区划代码", converter = DictConvert.class)
    @DictFormat("region_code") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer regionCode;

    @Schema(description = "从业类别", example = "1")
    @ExcelProperty(value = "从业类别", converter = DictConvert.class)
    @DictFormat("business_scope") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String employmentType;

    @Schema(description = "机动车驾驶证号")
    @ExcelProperty("机动车驾驶证号")
    private String licenseNo;

    @Schema(description = "驾驶员资格证号")
    @ExcelProperty("驾驶员资格证号")
    private String qualificationNo;

    @Schema(description = "初次领取驾驶证日期")
    @ExcelProperty("初次领取驾驶证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstLicenseDate;

    @Schema(description = "驾驶证有效期限起")
    @ExcelProperty("驾驶证有效期限起")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate licenseValidFrom;

    @Schema(description = "驾驶证有效期限止")
    @ExcelProperty("驾驶证有效期限止")
    private String licenseValidTo;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "状态（0正常 1停用）", converter = DictConvert.class)
    @DictFormat("common_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
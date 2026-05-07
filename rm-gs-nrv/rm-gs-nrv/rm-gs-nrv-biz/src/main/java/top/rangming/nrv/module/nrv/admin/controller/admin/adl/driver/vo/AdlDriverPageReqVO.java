package top.rangming.nrv.module.nrv.admin.controller.admin.adl.driver.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 驾驶员信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AdlDriverPageReqVO extends PageParam {

    @Schema(description = "姓名", example = "李四")
    private String name;

    @Schema(description = "身份证号", example = "123456784198892856858")
    private String idcardNo;

    @Schema(description = "注册地行政区划代码")
    private Integer regionCode;

    @Schema(description = "从业类别", example = "1")
    private String employmentType;

    @Schema(description = "机动车驾驶证号")
    private String licenseNo;

    @Schema(description = "驾驶员资格证号")
    private String qualificationNo;

    @Schema(description = "初次领取驾驶证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstLicenseDate;

    @Schema(description = "驾驶证有效期限起")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate licenseValidFrom;

    @Schema(description = "驾驶证有效期限止")
    private String licenseValidTo;

    @Schema(description = "状态（0正常 1停用）", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
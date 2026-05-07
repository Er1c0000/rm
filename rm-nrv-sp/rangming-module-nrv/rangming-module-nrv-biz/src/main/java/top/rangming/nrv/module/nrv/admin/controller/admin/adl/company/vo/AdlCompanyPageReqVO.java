package top.rangming.nrv.module.nrv.admin.controller.admin.adl.company.vo;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 企业信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AdlCompanyPageReqVO extends PageParam {

    @Schema(description = "企业名称", example = "李四")
    private String name;

    @Schema(description = "法人代表姓名", example = "芋艿")
    private String legalName;

    @Schema(description = "统一社会信用代码")
    private String uscc;

    @Schema(description = "注册地行政区划代码")
    private Integer regionCode;

    @Schema(description = "经营许可证号码")
    private String licenseNo;

    @Schema(description = "许可证有效截止日期")
    private LocalDate validTo;

    @Schema(description = "公司经营范围")
    private String businessScope;

}
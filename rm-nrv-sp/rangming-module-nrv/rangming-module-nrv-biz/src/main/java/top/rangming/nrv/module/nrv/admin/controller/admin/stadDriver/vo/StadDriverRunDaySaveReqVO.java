package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 驾驶员日营运情况统计新增/修改 Request VO")
@Data
public class StadDriverRunDaySaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "27771")
    private Long id;

    @Schema(description = "统计日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统计日期不能为空")
    private String showDate;

    @Schema(description = "所属地区")
    private String address;

    @Schema(description = "公司标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "24124")
    @NotEmpty(message = "公司标识不能为空")
    private String companyId;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    private String driverName;

    @Schema(description = "机动车驾驶证号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29836")
    @NotEmpty(message = "机动车驾驶证号不能为空")
    private String licenseId;

    @Schema(description = "驾驶员是否许可")
    private Integer isAllowPerson;

    @Schema(description = "日接单数", example = "2410")
    private Integer orderCount;

    @Schema(description = "日载客里程（公里）")
    private Double driveMile;

    @Schema(description = "日载客时间（分钟）")
    private Integer driveTime;

    @Schema(description = "日营收金额（元）", example = "4188")
    private Double factPrice;

    @Schema(description = "驾驶员参营时长（分钟）")
    private Integer onLineTime;

}
package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 从业人员月排名中间处理新增/修改 Request VO")
@Data
public class StadDriverRankMiddleSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5934")
    private Integer id;

    @Schema(description = "统计日期")
    private Long payDate;

    @Schema(description = "上车位置行政区划编号")
    private String address;

    @Schema(description = "企业标识", example = "4163")
    private String companyId;

    @Schema(description = "驾驶证号", example = "2797")
    private String licenseId;

    @Schema(description = "驾驶员姓名", example = "张三")
    private String driverName;

    @Schema(description = "单日接单量", example = "32564")
    private Integer orderCount;

    @Schema(description = "单日载客里程")
    private Double driveMile;

    @Schema(description = "单日实收金额", example = "31045")
    private Double factPrice;

}
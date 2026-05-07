package top.rangming.nrv.module.nrv.admin.controller.admin.stadDriver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 从业人员月排名新增/修改 Request VO")
@Data
public class StadDriverRankSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3694")
    private Integer id;

    @Schema(description = "统计时间")
    private Long showDate;

    @Schema(description = "企业id", example = "32527")
    private String companyId;

    @Schema(description = "统计名称", example = "张三")
    private String name;

    @Schema(description = "统计数据值")
    private Double orderData;

    @Schema(description = "1.收入 2 接单  3里程", example = "1")
    private Integer type;

    @Schema(description = "类型")
    private String address;

    @Schema(description = "证件id", example = "23646")
    private String licenseId;

}
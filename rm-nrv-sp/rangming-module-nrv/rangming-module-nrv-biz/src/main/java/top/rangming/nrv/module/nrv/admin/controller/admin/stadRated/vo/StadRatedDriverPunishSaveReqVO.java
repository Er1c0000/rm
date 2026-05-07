package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 驾驶员处罚信息统计新增/修改 Request VO")
@Data
public class StadRatedDriverPunishSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14139")
    private Long id;

    @Schema(description = "公司标识", example = "8593")
    private String companyId;

    @Schema(description = "机动车驾驶证编号", example = "5205")
    private String licenseId;

    @Schema(description = "处罚时间")
    private Long punishTime;

    @Schema(description = "处罚原因", example = "不对")
    private String punishReason;

    @Schema(description = "处罚结果")
    private String punishResult;

    @Schema(description = "预留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "公司名称", example = "赵六")
    private String companyName;

    @Schema(description = "上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    private String driverName;

    @Schema(description = "驾驶员资格证号")
    private String certificateNo;

}
package top.rangming.dt.module.dt.controller.admin.evaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 评价信息新增/修改 Request VO")
@Data
public class EvaluationSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5139")
    private Long id;

    @Schema(description = "培训机构编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "培训机构编号不能为空")
    private String inscode;

    @Schema(description = "培训机构名称", example = "赵六")
    private String schoolName;

    @Schema(description = "学员编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "学员编号不能为空")
    private String stunum;

    @Schema(description = "评价对象编号：教练员或培训机构编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "评价对象编号：教练员或培训机构编号不能为空")
    private String evalobject;

    @Schema(description = "评价对象类型  1:教练员  2:培训机构", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "评价对象类型  1:教练员  2:培训机构不能为空")
    private Integer type;

    @Schema(description = "总体满意度  	1:一星	2:二星	3:三星	4:四星	5:五星（最满意）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总体满意度  	1:一星	2:二星	3:三星	4:四星	5:五星（最满意）不能为空")
    private Integer overall;

    @Schema(description = "培训部分	1:第一部分	2:第二部分	3:第三部分	4:第四部分")
    private Integer part;

    @Schema(description = "评价时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "评价时间不能为空")
    private LocalDateTime evaluatetime;

    @Schema(description = "评价用语列表,英文逗号分隔")
    private String srvmanner;

    @Schema(description = "个性化评价")
    private String teachlevel;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "更新人")
    private String updateBy;

    @Schema(description = "租户编号")
    private Integer tenantId;

    @Schema(description = "评价内容")
    private String content;
}
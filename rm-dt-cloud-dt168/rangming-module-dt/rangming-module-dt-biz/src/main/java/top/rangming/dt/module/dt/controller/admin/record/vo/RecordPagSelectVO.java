package top.rangming.dt.module.dt.controller.admin.record.vo;

import top.rangming.dt.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import static top.rangming.dt.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
@Builder
@Schema(description = "管理后台 - 商品 SPU 分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RecordPagSelectVO extends PageParam {

    @Schema(description = "归属机构编号")
    private String inscode;
    @Schema(description = "学生编号")
    private String stunum;
    @Schema(description = "学生姓名")
    private String studentName;
    @Schema(description = "证件号码")
    private String cardNumber;
    @Schema(description = "教练姓名")
    private String coachName;
    @Schema(description = "车牌号")
    private String licnum;
    @Schema(description = "科目")
    private Integer subjectid;
    @Schema(description = "日志类型")
    private Integer busiType;
    @Schema(description = "C1C2")
    private String traintype;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reqstarttime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reqendtime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;
    private Integer checkState;
    private List<String> stunumList;


}

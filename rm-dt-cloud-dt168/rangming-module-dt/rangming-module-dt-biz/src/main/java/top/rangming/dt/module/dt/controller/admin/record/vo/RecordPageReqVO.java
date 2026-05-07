package top.rangming.dt.module.dt.controller.admin.record.vo;


import cn.hutool.core.date.DateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 电子日志信息分页 Request VO")
public class RecordPageReqVO {

    @Schema(description = "归属机构")
    private String schoolname;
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
    private Date starttime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endtime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    private Integer checkState;
    private Integer pageNo;     // 当前页码
    private Integer pageSize;   // 每页大小


}

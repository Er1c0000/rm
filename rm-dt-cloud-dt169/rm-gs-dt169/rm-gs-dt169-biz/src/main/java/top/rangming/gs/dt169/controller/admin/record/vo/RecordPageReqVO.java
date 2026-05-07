package top.rangming.gs.dt169.controller.admin.record.vo;


import cn.hutool.core.date.DateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 电子日志信息分页 Request VO")
public class RecordPageReqVO {

    @Schema(description = "归属机构")
    private String schoolName;

    @Schema(description = "学生姓名")
    private String studentName;

    @Schema(description = "证件号码")
    private String idcard;

    @Schema(description = "教练姓名")
    private String coachName;

    @Schema(description = "车牌号码")
    private String licnum;

    @Schema(description = "日志类型")
    private Integer busiType;

    @Schema(description = "审核状态")
    private Integer checkState;

    @Schema(description = "管辖机构ID")
    private Integer jurid;

    @Schema(description = "区域编号")
    private String district;

    @Schema(description = "科目")
    private Integer subjectid;

    @Schema(description = "C1C2")
    private String traintype;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    private Integer pageNo;     // 当前页码
    private Integer pageSize;   // 每页大小


}

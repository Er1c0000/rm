package top.rangming.gs.dt169.controller.admin.record.vo;


import cn.hutool.core.date.DateTime;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Date;

@Schema(description = "管理后台 - 电子日志信息分页 Response VO")
@Data
@ToString(callSuper = true)
public class RecordPageResVO {
    //序号根据返回数量
    private String reasondesc;
    @Schema(description = "日志编号")
    @ExcelProperty("电子教学日志编号")
    private String recnum; //把id返回去方便点击详情时定位

    @Schema(description = "地市")
    @ExcelProperty("地市")
    private String cityName;

    @Schema(description = "管辖机构")
    @ExcelProperty("管辖机构")
    private String jurisdictionName;


    @Schema(description = "归属机构")
    @ExcelProperty("归属机构")
    private String schoolname;

    @Schema(description = "学生姓名")
    @ExcelProperty("学生姓名")
    private String studentName;

    @Schema(description = "学生编号")
    @ExcelProperty("学生编号")
    private String stunum;

    @Schema(description = "证件号码")
    @ExcelProperty("证件号码")
    private String cardNumber;

    @Schema(description = "教练姓名")
    @ExcelProperty("教练名字")
    private String coachName;

    @Schema(description = "车牌号")
    @ExcelProperty("车牌号")
    private String licnum;

    @Schema(description = "科目")
    @ExcelProperty("科目")
    private Integer subjectid;

    @Schema(description = "日志类型")
    @ExcelProperty("日志类型")
    private Integer busiType;

    @Schema(description = "训练车型")
    @ExcelProperty("训练车型")
    private String traintype;

    @Schema(description = "累计培训时长，单位：分钟")
    @ExcelProperty("累计培训时长（分钟）")
    private Integer totalTime;

    @Schema(description = "初审有效时长，单位：分钟")
    @ExcelProperty("初审有效时长（分钟）")
    private Integer examValidtime;

    @Schema(description = "复审有效时长，单位：分钟")
    @ExcelProperty("复审有效时长（分钟）")
    private Integer reexamValidtime;

    @Schema(description = "终审有效时长，单位：分钟")
    @ExcelProperty("终审有效时长（分钟）")
    private Integer lastexamValidtime;


    @Schema(description = "审核状态")
    @ExcelProperty("审核状态")
    private Integer checkState;



    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date starttime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date endtime;


}

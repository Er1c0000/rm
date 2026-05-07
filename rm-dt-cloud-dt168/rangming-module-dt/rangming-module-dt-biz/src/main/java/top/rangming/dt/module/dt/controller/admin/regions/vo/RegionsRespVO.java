package top.rangming.dt.module.dt.controller.admin.regions.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 驾校教学区域 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RegionsRespVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31954")
    @ExcelProperty("自增id")
    private Integer id;

    @Schema(description = "培训机构编号	统一编号")
    @ExcelProperty("培训机构编号	统一编号")
    private String inscode;

    @Schema(description = "驾校名称", example = "王五")
    @ExcelProperty("驾校名称")
    private String schoolName;

    @Schema(description = "教学区域编号	计时平台顺序编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("教学区域编号	计时平台顺序编号")
    private String seq;

    @Schema(description = "教学区域名称", example = "张三")
    @ExcelProperty("教学区域名称")
    private String regionsName;

    @Schema(description = "场地图片")
    @ExcelProperty("场地图片")
    private String album;

    @Schema(description = "教学区域地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("教学区域地址")
    private String address;

    @Schema(description = "教学区域面积	单位:m2", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("教学区域面积	单位:m2")
    private String area;

    @Schema(description = "教学区域类型1：科目二； 2：科目三", example = "1")
    @ExcelProperty("教学区域类型1：科目二； 2：科目三")
    private Integer type;

    @Schema(description = "培训车型	下列编码可多选，以英文逗号分隔 A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("培训车型	下列编码可多选，以英文逗号分隔 A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String vehicletype;

    @Schema(description = "多边形坐标序列	经度1，纬度1；经度2，纬度2；经度3，纬度3； ……")
    @ExcelProperty("多边形坐标序列	经度1，纬度1；经度2，纬度2；经度3，纬度3； ……")
    private String polygon;

    @Schema(description = "可容纳车辆数")
    @ExcelProperty("可容纳车辆数")
    private String totalvehnum;

    @Schema(description = "已投放车辆数")
    @ExcelProperty("已投放车辆数")
    private String curvehnum;

    @Schema(description = "类型：1主训练场  2分训场", example = "1")
    @ExcelProperty("类型：1主训练场  2分训场")
    private Integer siteType;

    @Schema(description = "场地性质（租赁/自有）")
    @ExcelProperty("场地性质（租赁/自有）")
    private String regionProperty;

    @Schema(description = "排序", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("排序")
    private Integer sort;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核")
    private Integer checkStatus;

    @Schema(description = "信息来源 1:驾校,2:计时首次提交,3:计时", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("信息来源 1:驾校,2:计时首次提交,3:计时")
    private Integer sourceType;

    @Schema(description = "评论数量")
    @ExcelProperty("评论数量")
    private Integer commentNum;

    @Schema(description = "综合评分")
    @ExcelProperty("综合评分")
    private Integer commentScore;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String createBy;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "更新人")
    @ExcelProperty("更新人")
    private String updateBy;

    @Schema(description = "删除时间")
    @ExcelProperty("删除时间")
    private LocalDateTime deletedAt;

    @Schema(description = "删除状态:delstatus  0-正常   1.删除", example = "2")
    @ExcelProperty("删除状态:delstatus  0-正常   1.删除")
    private Integer delstatus;

    @Schema(description = "文件ID", example = "2617")
    @ExcelProperty("文件ID")
    private String fileId;

    @Schema(description = "备案时间")
    @ExcelProperty("备案时间")
    private LocalDateTime syncTime;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    private LocalDateTime checkTime;

    @Schema(description = "培训机构编号	社会统一信用代码")
    private String creditcode;


}
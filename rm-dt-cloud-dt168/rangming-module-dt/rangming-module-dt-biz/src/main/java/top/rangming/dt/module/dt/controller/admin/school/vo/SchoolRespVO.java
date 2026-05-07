package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 培训机构表，即驾校 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SchoolRespVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14178")
    @ExcelProperty("自增id")
    private Integer id;

    @Schema(description = "培训机构编号")
    @ExcelProperty("培训机构编号")
    private String inscode;

    @Schema(description = "关联 system_area 表的 id, 通常存储最末级，如区县ID", example = "13839")
    @ExcelProperty("关联 system_area 表的 id, 通常存储最末级，如区县ID")
    private Integer areaId;

    @Schema(description = "培训机构名称/填写名称全称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("培训机构名称/填写名称全称")
    private String schoolname;

    @Schema(description = "培训机构简称/填写简称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("培训机构简称/填写简称")
    private String shortname;

    @Schema(description = "培训机构介绍")
    @ExcelProperty("培训机构介绍")
    private String introduce;

    @Schema(description = "经营许可证编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("经营许可证编号")
    private String licnum;

    @Schema(description = "经营许可日期/YYYY-MM-DD", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("经营许可日期/YYYY-MM-DD")
    private LocalDateTime licetime;

    @Schema(description = "营业执照注册号/营业执照号与社会信用代码至少有1个不为空")
    @ExcelProperty("营业执照注册号/营业执照号与社会信用代码至少有1个不为空")
    private String business;

    @Schema(description = "统一社会信用代码")
    @ExcelProperty("统一社会信用代码")
    private String creditcode;

    @Schema(description = "驾校图片")
    @ExcelProperty("驾校图片")
    private String album;

    @Schema(description = "培训机构地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("培训机构地址")
    private String address;

    @Schema(description = "经纬度")
    @ExcelProperty("经纬度")
    private String location;

    @Schema(description = "法人代表", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("法人代表")
    private String legal;

    @Schema(description = "联系人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("联系人")
    private String contact;

    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("联系电话")
    private String phone;

    @Schema(description = "经营范围/下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("经营范围/下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String busiscope;

    @Schema(description = "经营状态/采用1位数字码，定义如下： 1:营业 2:停业 3:整改 4:停业整顿 5:歇业 6:注销 7=停训,8=停止招生9:其他 dict_school_busistatus", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("经营状态/采用1位数字码，定义如下： 1:营业 2:停业 3:整改 4:停业整顿 5:歇业 6:注销 7=停训,8=停止招生9:其他 dict_school_busistatus")
    private Integer busistatus;

    @Schema(description = "分类等级/1:一级 2:二级 3:三级 dict_school_level", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("分类等级/1:一级 2:二级 3:三级 dict_school_level")
    private Integer schoollevel;

    @Schema(description = "教练员总数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("教练员总数")
    private String coachnumber;

    @Schema(description = "考核员总数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("考核员总数")
    private String grasupvnum;

    @Schema(description = "安全员总数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安全员总数")
    private String safmngnum;

    @Schema(description = "教练车总数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("教练车总数")
    private String tracarnum;

    @Schema(description = "教室总面积")
    @ExcelProperty("教室总面积")
    private String classroom;

    @Schema(description = "理论教室面积")
    @ExcelProperty("理论教室面积")
    private String thclassroom;

    @Schema(description = "教练场总面积")
    @ExcelProperty("教练场总面积")
    private String praticefield;

    @Schema(description = "信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA")
    @ExcelProperty("信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA")
    private Integer reputationLevel;

    @Schema(description = "信誉状态：dict_reputation_status 0:不变 1:上升 2:下降", example = "1")
    @ExcelProperty("信誉状态：dict_reputation_status 0:不变 1:上升 2:下降")
    private Integer reputationStatus;

    @Schema(description = "相册")
    @ExcelProperty("相册")
    private String photos;

    @Schema(description = "投诉数量")
    @ExcelProperty("投诉数量")
    private Integer complaintNum;

    @Schema(description = "最近投诉时间")
    @ExcelProperty("最近投诉时间")
    private LocalDateTime complaintAt;

    @Schema(description = "排序")
    @ExcelProperty("排序")
    private Integer sort;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 5.解除备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 5.解除备案")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核")
    private Integer checkStatus;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "删除时间")
    @ExcelProperty("删除时间")
    private LocalDateTime deleteTime;

    @Schema(description = "拉黑状态：dict_black_status 0未拉黑  1已拉黑", example = "1")
    @ExcelProperty("拉黑状态：dict_black_status 0未拉黑  1已拉黑")
    private Integer blackStatus;

    @Schema(description = "管辖机构ID", example = "23406")
    @ExcelProperty("管辖机构ID")
    private Integer jurid;

    @Schema(description = "驾校代码（公安）")
    @ExcelProperty("驾校代码（公安）")
    private String drivecode;

    @Schema(description = "备案时间")
    @ExcelProperty("备案时间")
    private LocalDateTime syncTime;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    private LocalDateTime checkTime;


    @Schema(description = "距离")
    private double distance;

    @Schema(description = "经度")
    private double longitude;

    @Schema(description = "纬度")
    private double latitude;

    // 新增字段：科二/科三平均通过率
    @Schema(description = "科二平均通过率")
    private String subject2PassRate;

    @Schema(description = "科三平均通过率")
    private String subject3PassRate;

    // 新增字段：科二/科三平均通过率
    @Schema(description = "科1平均通过率")
    private String subject1PassRate;

    @Schema(description = "科4平均通过率")
    private String subject4PassRate;

    @Schema(description = "小于距离")
    private double lessThanDistance;

    // 新增四个科目通过率字段
    @Schema(description = "科一平均通过率")
    private Double subject1Rate;  // 科目一平均通过率
    @Schema(description = "科二平均通过率")
    private Double subject2Rate;  // 科目二平均通过率
    @Schema(description = "科三平均通过率")
    private Double subject3Rate;  // 科目三平均通过率
    @Schema(description = "科四平均通过率")
    private Double subject4Rate;  // 科目四平均通过率


    //legal_person_name
    private String legalPersonName;
    //legal_person_id
    private String legalPersonId;
    //legal_person_phone
    private String legalPersonPhone;
    //bank_name
    private String bankName;
    //bank_province
    private String bankProvince;
    //bank_city
    private String bankCity;
    //bank_branch
    private String bankBranch;
    //company_account_name
    private String companyAccountName;
    //company_account_number
    private String companyAccountNumber;
    //timing_institution
    private String timingInstitution;

    private String email;

    private LocalDateTime establish_date;

    private double registerCapital;

    private String website;

    private String busisLicense;
    private String driveLicense;
    private String legalCard1;
    private String legalCard2;

}
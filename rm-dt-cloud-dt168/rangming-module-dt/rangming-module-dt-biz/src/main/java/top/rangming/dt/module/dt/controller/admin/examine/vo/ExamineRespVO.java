package top.rangming.dt.module.dt.controller.admin.examine.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 考核员信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ExamineRespVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8351")
    @ExcelProperty("自增id")
    private Integer id;

    @Schema(description = "关联的系统用户ID (对应 sys_user.user_id)", example = "6151")
    @ExcelProperty("关联的系统用户ID (对应 sys_user.user_id)")
    private Long sysUserId;

    @Schema(description = "考核员编号	统一编号")
    @ExcelProperty("考核员编号	统一编号")
    private String examnum;

    @Schema(description = "培训机构编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("培训机构编号")
    private String inscode;

    @Schema(description = "驾校名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("驾校名称")
    private String schoolName;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("姓名")
    private String examineName;

    @Schema(description = "性别	1:男性;2:女性", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("性别	1:男性;2:女性")
    private Integer sex;

    @Schema(description = "手机号码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("手机号码")
    private String mobile;

    @Schema(description = "联系地址")
    @ExcelProperty("联系地址")
    private String address;

    @Schema(description = "照片文件ID	成功上传的教练员头像文件ID")
    @ExcelProperty("照片文件ID	成功上传的教练员头像文件ID")
    private String photo;

    @Schema(description = "指纹图片ID	成功上传的指纹图片ID")
    @ExcelProperty("指纹图片ID	成功上传的指纹图片ID")
    private String fingerprint;

    @Schema(description = "驾驶证号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("驾驶证号")
    private String drilicence;

    @Schema(description = "驾驶证初领日期	YYYYMMDD", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("驾驶证初领日期	YYYYMMDD")
    private String fstdrilicdate;

    @Schema(description = "职业资格证号")
    @ExcelProperty("职业资格证号")
    private String occupationno;

    @Schema(description = "职业资格等级	1:一级 2:二级 3:三级 4:四级")
    @ExcelProperty("职业资格等级	1:一级 2:二级 3:三级 4:四级")
    private Integer occupationlevel;

    @Schema(description = "准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String dripermitted;

    @Schema(description = "准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    @ExcelProperty("准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String teachpermitted;

    @Schema(description = "供职状态	0:在职 1:离职", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("供职状态	0:在职 1:离职")
    private Integer employstatus;

    @Schema(description = "入职日期	YYYYMMDD", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入职日期	YYYYMMDD")
    private String hiredate;

    @Schema(description = "离职日期	YYYYMMDD")
    @ExcelProperty("离职日期	YYYYMMDD")
    private String leavedate;

    @Schema(description = "排序")
    @ExcelProperty("排序")
    private Integer sort;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核")
    private Integer checkStatus;

    @Schema(description = "信息来源 1:驾校,2:计时首次提交,3:计时", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("信息来源 1:驾校,2:计时首次提交,3:计时")
    private Integer sourceType;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "删除时间")
    @ExcelProperty("删除时间")
    private LocalDateTime deletedAt;

    @Schema(description = "删除状态:delstatus  0-正常   1.删除", example = "2")
    @ExcelProperty("删除状态:delstatus  0-正常   1.删除")
    private Integer delstatus;

    @Schema(description = "备案时间")
    @ExcelProperty("备案时间")
    private LocalDateTime syncTime;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    private LocalDateTime checkTime;

    @Schema(description = "证件类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("证件类型")
    private String cardType;

    @Schema(description = "证件号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("证件号")
    private String cardNumber;

}
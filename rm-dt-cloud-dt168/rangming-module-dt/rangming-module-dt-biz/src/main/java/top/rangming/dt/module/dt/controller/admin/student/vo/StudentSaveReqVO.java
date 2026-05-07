package top.rangming.dt.module.dt.controller.admin.student.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 学员基本信息新增/修改 Request VO")
@Data
public class StudentSaveReqVO extends BaseDO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7134")
    private Integer id;

    @Schema(description = "学员编号	统一编号")
    private String stunum;

    @Schema(description = "培训机构编号	统一编号", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "培训机构编号	统一编号不能为空")
    private String inscode;

    @Schema(description = "驾校名称", example = "赵六")
    private String schoolName;

    @Schema(description = "证件类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotEmpty(message = "证件类型不能为空")
    private String cardType;

    @Schema(description = "证件号", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "证件号不能为空")
    private String cardNumber;

    @Schema(description = "国籍", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "国籍不能为空")
    private String nationality;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    //@NotEmpty(message = "姓名不能为空")
    private String studentName;

    @Schema(description = "性别	1:男性;2:女性 dict_sex", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotNull(message = "性别	1:男性;2:女性 dict_sex不能为空")
    private Integer sex;

    @Schema(description = "手机号码", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "手机号码不能为空")
    private String phone;

    @Schema(description = "联系地址")
    private String address;

    @Schema(description = "照片文件ID	成功上传的学员头像照片文件ID", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "照片文件ID	成功上传的学员头像照片文件ID不能为空")
    private String photo;

    @Schema(description = "准许文件照片文件ID")
    private String photo1;

    @Schema(description = "指纹图片ID")
    private String fingerprint;

    @Schema(description = "业务类型	0:初领 1:增领 9:其他 dict_business_type", example = "1")
    private Integer busitype;

    @Schema(description = "驾驶证号")
    private String drilicnum;

    @Schema(description = "驾驶证初领日期	YYYYMMDD")
    private LocalDateTime fstdrilicdate;

    @Schema(description = "原准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", example = "2")
    private String perdritype;

    @Schema(description = "培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotEmpty(message = "培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P不能为空")
    private String traintype;

    @Schema(description = "报名时间	YYYYMMDD", requiredMode = Schema.RequiredMode.REQUIRED)
   // @NotEmpty(message = "报名时间	YYYYMMDD不能为空")
    private LocalDateTime applydate;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "总培训学时")
    private Integer totalStudyTime;

    @Schema(description = "当前已完成的培训学时")
    private Integer nowStudyTime;

    @Schema(description = "总培训里程")
    private Integer totalStudyKm;

    @Schema(description = "当前已完成的培训里程")
    private Integer nowStudyKm;

    @Schema(description = "报名金额")
    private BigDecimal applyFee;

    @Schema(description = "银行账户", example = "4349")
    private String bankAccount;

    @Schema(description = "余额")
    private BigDecimal balance;

    @Schema(description = "是否评价：0 未评价 1已评价")
    private Integer isComment;

    @Schema(description = "学员类型：1-首次学车学员 2-其他驾校转学学员", example = "2")
    private Integer type;

    @Schema(description = "学员状态：1-正在学习，2-正在申请退学，3-正在申请转学中，4-已退学，5-已结业", example = "1")
    private Integer status;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotNull(message = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案不能为空")
    private Integer syncStatus;

    @Schema(description = "学员来源：1-监管平台，2-计时平台", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    //@NotNull(message = "学员来源：1-监管平台，2-计时平台不能为空")
    private Integer sourcesType;

    @Schema(description = "删除时间")
    private LocalDateTime deletedAt;

    @Schema(description = "备案时间")
    private LocalDateTime syncTime;

    @Schema(description = "报名订单号")
    private String enrollId;


    @Schema(description = "驾校唯一表示编码")
    private String creditcode;

    private Integer payStatus;

}
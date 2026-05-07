package top.rangming.dt.module.dt.dal.dataobject.student;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * JP系统学员报名实体（与JP系统字段完全一致）
 */
@Data
@ToString
@EqualsAndHashCode(callSuper = false)
@TableName("sh_customer_enroll") // 仅为JP系统表名，DT系统无需创建该表
@TenantIgnore
public class ShCustomerEnroll {
    private static final long serialVersionUID = 1L;

    /** 报名流水号（JP系统唯一标识，对应DT的enrollId） */
    @TableId(value = "enroll_id", type = IdType.ASSIGN_UUID)
    private String enrollId;

    /** 关联用户ID（JP系统内部ID） */
    private Long custId;

    /** 学员姓名（对应DT的studentName） */
    private String name;

    /** 学员编号（JP系统内部编号，对应DT的stunum） */
    @TableField("s_id")
    private String sid;

    /** 证件类型（1=身份证，2=护照，对应DT的cardType） */
    private Long cardType;

    /** 证件号（对应DT的cardNumber） */
    private String idCard;

    /** 国籍 */
    private String nationality;

    /** 性别（1=男，2=女，对应DT的sex） */
    private Long sex;

    /** 手机号码（对应DT的phone） */
    private String phone;

    /** 联系地址（对应DT的address） */
    private String address;

    /** 照片URL（对应DT的photo） */
    private String photo;

    /** 业务类型（0=初领，1=增领，9=其他，对应DT的busitype） */
    private String busiType;

    /** 驾驶证号（增领业务必填，对应DT的drilicnum） */
    private String drilicnum;

    /** 驾驶证初领日期（对应DT的fstdrilicdate） */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fstdrilicDate;

    /** 原准驾车型（如C1，对应DT的perdritype） */
    private String perdriType;

    /** 培训车型（如C1，对应DT的traintype） */
    private String trainType;

    /** JP系统驾校ID（内部字段，DT系统用creditcode校验） */
    private Long driveId;

    /** 驾校名称（JP系统存储，辅助校验） */
    private String driveName;

    /** 总金额（对应DT的applyFee） */
    private BigDecimal amount;

    /** 报名状态（1=资料填报中，3=部分支付，4=支付完成，对应DT的payStatus） */
    private Long status;

    /** 转学标志（1=转学，2=正常，对应DT的type） */
    private String transferFlag;

    /** 报名创建时间（对应DT的applydate） */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /** 驾校统一信用代码（核心校验字段，对应DT的creditcode） */
    //private String creditcode;

    /** es企业id（核心校验字段，用来关联企业，EsEnterpriseId） */
    private Integer EsEnterpriseId;

    // ---------------------- 以下为JP系统冗余字段（DT系统无需使用，仅为序列化兼容） ----------------------
    @TableField(exist = false)
    private String fstdrilicDateStr;
    @TableField(exist = false)
    private String drivearea;
    private String carType;
    private BigDecimal payamount;
    private BigDecimal otheramt;
    private BigDecimal courseamt;
    private BigDecimal settleamt;
    private BigDecimal payfee;
    private BigDecimal enrolAmount;
    private BigDecimal nottgAmt;
    private BigDecimal realtgAmt;
    private String jsstatus;
    private Long istg;
    private Long upFlag;
    private Integer upCnt;
    private LocalDateTime updateTime;
    @TableField(exist = false)
    private List<Long> driveids;
    @TableField(exist = false)
    private String startTime;
    @TableField(exist = false)
    private String endTime;
    private String startStepid;
    private String transfertypeFlag;
    private String area;
    private String remark;
    private Long courseid;
    private String coursename;
    private String coursedesc;
    @TableField(exist = false)
    private String oldidCard;
    private Long bankId;
    private LocalDateTime paytime;
    @TableField(exist = false)
    private String startStepName;
    private String corpflg;
    @TableField(exist = false)
    private String corpname;
    @TableField(exist = false)
    private String appurl;
    private String tjname;
    @TableField(exist = false)
    private List<Long> areacodes;
    private String thirdflag;
    private String amountflag;
    private String amttype;
    private String amtdata;
    private String notifyurl;

}
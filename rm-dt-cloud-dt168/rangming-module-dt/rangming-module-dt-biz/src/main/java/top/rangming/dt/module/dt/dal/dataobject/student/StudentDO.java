package top.rangming.dt.module.dt.dal.dataobject.student;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 学员基本信息 DO
 *
 * @author KB
 */
@TableName("dt_student")
@KeySequence("dt_student_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StudentDO extends BaseDO {

    /**
     * 自增id
     */
    @TableId
    private Integer id;
    /**
     * 学员编号	统一编号
     */
    private String stunum;
    /**
     * 关联的会员用户ID (对应 member_user.user_id)
     */
    private Long memberUserId;
    /**
     * 培训机构编号	统一编号
     */
    private String inscode;
    /**
     * 驾校名称
     */
    private String schoolName;
    /**
     * 证件类型
     */
    private String cardType;
    /**
     * 证件号
     */
    private String cardNumber;
    /**
     * 国籍
     */
    private String nationality;
    /**
     * 姓名
     */
    private String studentName;
    /**
     * 性别	1:男性;2:女性 dict_sex
     */
    private Integer sex;
    /**
     * 手机号码
     */
    private String phone;
    /**
     * 联系地址
     */
    private String address;
    /**
     * 照片文件ID	成功上传的学员头像照片文件ID
     */
    private String photo;
    /**
     * 准许文件照片文件ID
     */
    private String photo1;
    /**
     * 指纹图片ID
     */
    private String fingerprint;
    /**
     * 业务类型	0:初领 1:增领 9:其他 dict_business_type
     */
    private Integer busitype;
    /**
     * 驾驶证号
     */
    private String drilicnum;
    /**
     * 驾驶证初领日期	YYYYMMDD
     */
    private LocalDateTime fstdrilicdate;
    /**
     * 原准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String perdritype;
    /**
     * 培训车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String traintype;
    /**
     * 报名时间	YYYYMMDD
     */
    private LocalDateTime applydate;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 总培训学时
     */
    private Integer totalStudyTime;
    /**
     * 当前已完成的培训学时
     */
    private Integer nowStudyTime;
    /**
     * 总培训里程
     */
    private Integer totalStudyKm;
    /**
     * 当前已完成的培训里程
     */
    private Integer nowStudyKm;
    /**
     * 报名金额
     */
    private BigDecimal applyFee;
    /**
     * 银行账户
     */
    private String bankAccount;
    /**
     * 余额
     */
    private BigDecimal balance;
    /**
     * 是否评价：0 未评价 1已评价
     */
    private Integer isComment;
    /**
     * 学员类型：1-首次学车学员 2-其他驾校转学学员
     */
    private Integer type;
    /**
     * 学员状态：1-正在学习，2-正在申请退学，3-正在申请转学中，4-已退学，5-已结业
     */
    private Integer status;
    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    private Integer syncStatus;
    /**
     * 学员来源：1-监管平台，2-计时平台
     */
    private Integer sourcesType;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;

    private String enrollId;

    private String creditcode;


    private Integer payStatus;

}
package top.rangming.dt.module.dt.dal.dataobject.examine;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 考核员信息 DO
 *
 * @author KB
 */
@TableName("dt_examiner")
@KeySequence("dt_examine_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class ExamineDO extends BaseDO {

    /**
     * 自增id
     */
    @TableId
    private Integer id;
    /**
     * 关联的系统用户ID (对应 sys_user.user_id)
     */
    private Long sysUserId;
    /**
     * 考核员编号	统一编号
     */
    private String examnum;
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 驾校名称
     */
    private String schoolName;
    /**
     * 姓名
     */
    private String examineName;
    /**
     * 性别	1:男性;2:女性
     */
    private Integer sex;
    /**
     * 手机号码
     */
    private String mobile;
    /**
     * 联系地址
     */
    private String address;
    /**
     * 照片文件ID	成功上传的教练员头像文件ID
     */
    private String photo;
    /**
     * 指纹图片ID	成功上传的指纹图片ID
     */
    private String fingerprint;
    /**
     * 驾驶证号
     */
    private String drilicence;
    /**
     * 驾驶证初领日期	YYYYMMDD
     */
    private String fstdrilicdate;
    /**
     * 职业资格证号
     */
    private String occupationno;
    /**
     * 职业资格等级	1:一级 2:二级 3:三级 4:四级
     */
    private Integer occupationlevel;
    /**
     * 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String dripermitted;
    /**
     * 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    private String teachpermitted;
    /**
     * 供职状态	0:在职 1:离职
     */
    private Integer employstatus;
    /**
     * 入职日期	YYYYMMDD
     */
    private String hiredate;
    /**
     * 离职日期	YYYYMMDD
     */
    private String leavedate;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    private Integer syncStatus;
    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核
     */
    private Integer checkStatus;
    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    private Integer sourceType;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
    /**
     * 删除状态:delstatus  0-正常   1.删除
     */
    private Integer delstatus;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;
    /**
     * 审核时间
     */
    private LocalDateTime checkTime;
    /**
     * 证件类型
     */
    private String cardType;
    /**
     * 证件号
     */
    private String cardNumber;

}
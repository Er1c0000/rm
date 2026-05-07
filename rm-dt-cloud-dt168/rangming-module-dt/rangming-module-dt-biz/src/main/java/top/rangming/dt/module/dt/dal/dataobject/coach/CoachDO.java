package top.rangming.dt.module.dt.dal.dataobject.coach;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 教练信息 DO
 *
 * @author KB
 */
@TableName("dt_coach")
@KeySequence("dt_coach_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class CoachDO extends BaseDO {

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
     * 教练员编号	统一编号
     */
    private String coachnum;
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 培训机构名称
     */
    private String schoolName;
    /**
     * 内部唯一标识
     */
    private String insideMark;
    /**
     * 姓名
     */
    private String coachName;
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
     * 准许文件照片文件ID
     */
    private String photo1;
    /**
     * 驾驶证图片文件id
     */
    private String photo2;
    /**
     * 图片文件id
     */
    private String photo3;
    /**
     * 图片文件id
     */
    private String photo4;
    /**
     * 指纹图片ID	成功上传的指纹图片ID
     */
    private String fingerprint;
    /**
     * 驾驶证照片文件id
     */
    private String drilicenseprint;
    /**
     * 驾驶证号
     */
    private String drilicence;
    /**
     * 驾驶证初领日期	YYYY-MM-DD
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
     * 准教科目
     */
    private String teachingsubjects;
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
     * 入职日期	YYYY-MM-DD
     */
    private String hiredate;
    /**
     * 离职日期	YYYY-MM-DD
     */
    private String leavedate;
    /**
     * 信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA
     */
    private Integer reputationLevel;
    /**
     * 信誉状态：dict_reputation_status 0:不变 1:上升 2:下降
     */
    private Integer reputationStatus;
    /**
     * 投诉数量
     */
    private Integer complaintNum;
    /**
     * 最近投诉时间
     */
    private LocalDateTime complaintAt;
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
    private Boolean sourceType;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
    /**
     * 拉黑状态：dict_black_status 0未拉黑  1已拉黑
     */
    private Integer blackStatus;
    /**
     * 删除状态:delstatus  0-正常   1.删除
     */
    private Integer delstatus;
    /**
     * 带教状态采用1位数字码，定义如下： 1:正常 2:停训
     */
    private Integer busistatus;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;
    /**
     * 审核时间
     */
    private LocalDateTime checkTime;
    /**
     * 是否有执教卡 0-没有 1-有
     */
    private Integer hascert;
    /**
     * 发卡日期
     */
    private LocalDateTime certdate;
    /**
     * 证书编码
     */
    private String certificateCode;
    /**
     * 证书编码二维码
     */
    private String certificateQrCode;
    /**
     * 姓名首字母拼音
     */
    private String namePy;
    /**
     * 证件类型
     */
    private String cardType;
    /**
     * 证件号
     */
    private String cardNumber;
    /**
     * 教龄
     */

    private Integer teachingAge;
    @TableField(exist = false)
    private Integer countTeachingAge;

    @TableField(exist = false)
    private Integer teachingAgeStart;

    @TableField(exist = false)
    private Integer teachingAgeEnd;
    /**
     * 个人简介
     */
    private String introduction;

    private String creditcode;

}
package top.rangming.dt.module.dt.dal.dataobject.teachsubject;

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
 * 学员阶段培训 DO
 *
 * @author 廖渝阳
 */
@TableName("dt_subject_training_record")
@KeySequence("dt_teach_subject_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class TeachSubjectDO extends BaseDO {

    /**
     * 唯一标识
     */
    @TableId
    private Integer id;
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 驾校名称
     */
    private String schoolName;
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 学员姓名
     */
    private String studentName;
    /**
     * 学员身份证号
     */
    private String idcard;
    /**
     * 培训部分：	1:第一部分；	2:第二部分；	3:第三部分；	4:第四部分
     */
    private Integer subject;
    /**
     * 培训部分总学时
     */
    private Integer totaltime;
    /**
     * 实车教学学时
     */
    private Integer vehicletime;
    /**
     * 课堂教学学时
     */
    private Integer classtime;
    /**
     * 模拟器教学学时
     */
    private Integer simulatortime;
    /**
     * 远程教学学时
     */
    private Integer networktime;
    /**
     * 培训车型：	00-无，01- A1，02-A2，03-A3，11-B1，12-B2，21-C1，22-C2，23-C3，24-C4，25-C5，31-D，32-E，33-F，41-M，42-N，43-P
     */
    private String teachtype;
    /**
     * 单位：分钟，本次上报本培训部分的初审总学时
     */
    private String duration;
    /**
     * 考核结果
     */
    private Integer examresult;
    /**
     * 培训里程,非第三部分时可置“0”
     */
    private String mileage;
    /**
     * 电子培训部分记录表PDF文件ID
     */
    private String pdfid;
    /**
     * 培训机构电子签章数据
     */
    private String esignature;
    /**
     * 学时组成 1：实车教学；2：课堂教学；3：模拟器教学；4：远程教学；5：混合
     */
    private String rectype;
    /**
     * 学时记录编号
     */
    private String recArray;
    /**
     * 初审状态 0=待审核,1=初审通过,2=初审不通过,3=预警  dict_review_status
     */
    private Integer checkStatus;
    /**
     * 初审预警原因或初审不通过原因
     */
    private String checkReasonid;
    /**
     * 审核不合格原因
     */
    private String reasonid;
    /**
     * 复审状态 0=待审核,1=复审通过,2=复审不通过
     */
    private Boolean isReview;
    /**
     * 复审时间
     */
    private LocalDateTime reviewTime;
    /**
     * 复审人
     */
    private String reviewBy;
    /**
     * 监管审核有效里程
     */
    private String validMileage;
    /**
     * 学时是否上报交管 1：是，0：否
     */
    private Integer isReport;
    /**
     * 阶段学时通过审核标志:1=人工审核,2=系统审核
     */
    private Integer valid;
    /**
     * 本次的审核认可总学时，单位min
     */
    private String validTime;
    /**
     * 本培训部分需要补学的学时，单位min
     */
    private String needFulTime;
    /**
     * 本次的审核合格总学时，单位min
     */
    private String qualifiedDuration;
    /**
     * 本次的审核不合格总学时，n分钟
     */
    private String totalInvalidTime;
    /**
     * 审查时间
     */
    private LocalDateTime checkedAt;
    /**
     * 创建人
     */
    private String createBy;
    /**
     * 更新人
     */
    private String updateBy;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;

}

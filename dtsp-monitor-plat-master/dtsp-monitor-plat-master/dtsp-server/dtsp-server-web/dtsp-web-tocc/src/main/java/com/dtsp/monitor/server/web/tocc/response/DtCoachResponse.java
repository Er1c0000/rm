package com.dtsp.monitor.server.web.tocc.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DtCoachResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 教练员编号	统一编号 */
    private String coachnum;

    /** 培训机构编号 */
    private String inscode;

    /** 培训机构名称 */
    private String schoolName;

    /** 内部唯一标识 */
    private String insideMark;

    /** 姓名 */
    private String coachName;

    /** 性别	1:男性;2:女性 */
    private Integer sex;

    /** 身份证号 */
    private String idcard;

    /** 手机号码 */
    private String mobile;

    /** 联系地址 */
    private String address;

    /** 照片文件ID	成功上传的教练员头像文件ID */
    private String photo;

    /** 转入转出证明文件id */
    private String photo1;

    /** 驾驶证照片文件id */
    private String photo2;
    /**
     * 成功上传的留底备案图片文件ID
     */
    private String photo3;

    /**
     * 执教证证图片文件id
     */
    private String photo4;

    /**
     * 行驶证文件照片文件ID
     */
    private String drilicenseprint;


    /** 指纹图片ID	成功上传的指纹图片ID */
    private String fingerprint;

    /** 驾驶证号 */
    private String drilicence;

    /** 驾驶证初领日期	YYYYMMDD */
    private String fstdrilicdate;

    /** 职业资格证号 */
    private String occupationno;

    /** 职业资格等级	1:一级 2:二级 3:三级 4:四级 */
    private Integer occupationlevel;

    /** 准教科目 */
    private String teachingsubjects;

    /** 准驾车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    private String dripermitted;

    /** 准教车型	下列编码单选： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P */
    private String teachpermitted;

    /** 供职状态	0:在职 1:离职 */
    private Integer employstatus;


    /** 入职日期	YYYYMMDD */
    private String hiredate;

    /** 离职日期	YYYYMMDD */
    private String leavedate;

    /** 信誉等级：dict_reputation_level 0:-- 1:B 2:A 3:AA 4:AAA */
    private Integer reputationLevel;

    /** 信誉状态：dict_reputation_status 0:不变 1:上升 2:下降 */
    private Integer reputationStatus;

    /** 投诉数量 */
    private Integer complaintNum;

    /** 最近投诉时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime complaintAt;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    private Integer syncStatus;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    private Integer checkStatus;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    private Integer sourceType;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    private Integer blackStatus;


    /** delstatus  0-正常   1.删除*/
    private Integer delstatus;

    private Integer busistatus;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

}
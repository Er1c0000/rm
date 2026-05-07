package com.dtsp.monitor.server.web.tocc.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DtTeachRecorddtlResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    private Long id;

    /**
     * 培训科目ID，对应1、2、3、4
     */
    private Integer subjectid;

    /**
     * 课堂id
     */
    private String classId;

    /**
     * 培训机构编号
     */
    private String inscode;

    /**
     * 学员编号
     */
    private String stunum;

    /**
     * 教练员编号
     */
    private String coachnum;

    /**
     * 教练名称
     */
    private String coachName;

    /**
     * 教练车编号
     */
    private String carnum;

    /**
     * 车牌号码
     */
    private String licnum;

    /**
     * 计时终端编号
     */
    private String devnum;

    /**
     * 平台编号	计时平台或远程教育平台编号
     */
    private String platnum;

    /**
     * 电子教学日志编号
     */
    private String recnum;

    /**
     * 课程类型码 dt_common_class 1-实操 2-课堂教学 3-模拟器教学  4-远程教学
     */
    private Integer classCode;

    /**
     * 培训车型码 dt_common_traintype 数据字典维护，即C1、C2等
     */
    private String traintype;

    /**
     * 培训部分码 dict_rule_subject
     */
    private Integer partCode;

    /**
     * 培训项目码 dict_part_project
     */
    private String projectCode;

    /**
     * 课程编码
     */
    private String subjcode;

    /**
     * 签到照片文件id
     */
    private String photo1;

    private String photo1Url;

    /**
     * 随机照片文件id
     */
    private String photo2;

    private String photo2Url;

    /**
     * 签退照片文件id
     */
    private String photo3;

    private String photo3Url;

    /**
     * 培训开始时间
     */
    private String starttime;

    /**
     * 培训结束时间
     */
    private String endtime;

    /**
     * 培训学时	单位：min
     */
    private String duration;

    /**
     * 培训里程	单位：km，非实操时为0
     */
    private String mileage;

    /**
     * 培训平均速度	单位：km/h，非实操时为0
     */
    private String avevelocity;

    /**
     * 教练员点评
     */
    private String coacmt;

    /**
     * 总累计学时min
     */
    private Long total;

    /**
     * 第一部分累计学时min
     */
    private Long part1;

    /**
     * 第二部分总累计学时min
     */
    private Long part2;

    /**
     * 第三部分总累计学时min
     */
    private Long part3;

    /**
     * 第四部分总累计学时min
     */
    private Long part4;

    /**
     * 评价记录id 0：未评价
     */
    private Integer commentId;

    /**
     * 投诉记录id 0: 未投诉
     */
    private Integer complaintId;

    /**
     * 关联训练场地id，审核时更新
     */
    private Integer regionId;

    /**
     * 监管审核类型 1：手动审核，2：自动审核，3：手动+自动 dict_part_check_type
     */
    private Integer checkType;

    /**
     * 学时是否上报交管 1：是，0：否
     */
    private Integer isReport;

    /**
     * 审核不合格原因
     */
    private String reasonid;

    /**
     * 复审审核不合格原因
     */
    private String reasondesc;

    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;

    /**
     * 初审有效时长，单位：分钟
     */
    private Long examValidtime;

    /**
     * 复审有效时长，单位：分钟
     */
    private Long reexamValidtime;

    /**
     * 终审有效时长，单位：分钟
     */
    private Long lastexamValidtime;

    /**
     * 监管审核有效里程
     */
    private String validMileage;

    /**
     * 终审有效时长，单位：分钟
     */
    private Integer busiType;

    /**
     * 监管审核有效里程
     */
    private Integer appealStatus;

}
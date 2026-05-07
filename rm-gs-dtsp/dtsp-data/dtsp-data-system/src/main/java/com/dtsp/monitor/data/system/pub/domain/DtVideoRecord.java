package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class DtVideoRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * ID
     */
    private Long id;

    /**
     * 培训机构编号
     */
    @Excel(name = "培训机构编号")
    private String inscode;

    /**
     * 学员编号
     */
    @Excel(name = "学员编号")
    private String stunum;

    /**
     * 教练编号
     */
    @Excel(name = "教练编号")
    private String coachnum;

    /**
     * 课程
     */
    @Excel(name = "课程")
    private String subjcode;

    /**
     * 来源计时终端编号
     */
    @Excel(name = "来源计时终端编号")
    private String platnum;

    /**
     * 电子教学日志编号
     */
    @Excel(name = "电子教学日志编号")
    private String recnum;

    /**
     * 开始时间
     */
    @Excel(name = "开始时间")
    private String starttime;

    /**
     * 结束时间
     */
    @Excel(name = "结束时间")
    private String endtime;

    /**
     * 触发事件
     * 1：紧急报警主动上传；
     * 2：关车门后达到指定车速主动上传；
     * 3：侧翻报警主动上传；
     * 4：上客；
     * 5：定时录像；
     * 6：进区域；
     * 7：出区域；
     * 8：事故疑点(紧急刹车)；
     * 9：开车门；
     * 17：学员登录；
     * 18：学员登出；
     * 19：学员培训过程中。
     */
    @Excel(name = "触发事件 1：紧急报警主动上传； 2：关车门后达到指定车速主动上传；3：侧翻报警主动上传； 4：上客； 5：定时录像； 6：进区域； 7：出区域； 8：事故疑点(紧急刹车)； 9：开车门； 17：学员登录； 18：学员登出； 19：学员培训过程中。")
    private Integer event;

    /**
     * 成功上传的图片文件ID
     */
    @Excel(name = "成功上传的图片文件ID")
    private String fileid;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getInscode() {
        return inscode;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getStunum() {
        return stunum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
    }

    public String getCoachnum() {
        return coachnum;
    }

    public void setSubjcode(String subjcode) {
        this.subjcode = subjcode;
    }

    public String getSubjcode() {
        return subjcode;
    }

    public void setPlatnum(String platnum) {
        this.platnum = platnum;
    }

    public String getPlatnum() {
        return platnum;
    }

    public void setRecnum(String recnum) {
        this.recnum = recnum;
    }

    public String getRecnum() {
        return recnum;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public String getStarttime() {
        return starttime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEvent(Integer event) {
        this.event = event;
    }

    public Integer getEvent() {
        return event;
    }

    public void setFileid(String fileid) {
        this.fileid = fileid;
    }

    public String getFileid() {
        return fileid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("inscode", getInscode())
                .append("stunum", getStunum())
                .append("coachnum", getCoachnum())
                .append("subjcode", getSubjcode())
                .append("platnum", getPlatnum())
                .append("recnum", getRecnum())
                .append("starttime", getStarttime())
                .append("endtime", getEndtime())
                .append("event", getEvent())
                .append("fileid", getFileid())
                .append("createTime", getCreateTime())
                .append("createBy", getCreateBy())
                .append("updateTime", getUpdateTime())
                .append("updateBy", getUpdateBy())
                .toString();
    }
}
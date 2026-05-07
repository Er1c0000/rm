package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class DtTrainimgInfo extends BaseEntity {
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
     * 时间
     */
    @Excel(name = "时间")
    private String ptime;

    /**
     * 成功上传的图片文件ID
     */
    private String fileid;

    private String photourl;

    private String starttime;

    private String endtime;

    public String getStarttime() {
        return starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
    }

    public String getPhotourl() {
        return photourl;
    }

    public void setPhotourl(String photourl) {
        this.photourl = photourl;
    }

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

    public void setPtime(String ptime) {
        this.ptime = ptime;
    }

    public String getPtime() {
        return ptime;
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
                .append("ptime", getPtime())
                .append("fileid", getFileid())
                .append("createTime", getCreateTime())
                .append("createBy", getCreateBy())
                .append("updateTime", getUpdateTime())
                .append("updateBy", getUpdateBy())
                .toString();
    }

}

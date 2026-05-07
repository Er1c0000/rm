package com.dtsp.monitor.data.system.pub.domain;



import com.baomidou.mybatisplus.annotation.TableField;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * @version 1.8
 * @注释  学员结业对象 dt_student_graduate
 * @Author liuchuanping
 * @Date 2024-07-18 14:25
 */
public class DtStudentGraduate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    private String jurname;

    /** 驾校统一编号 */
    @Excel(name = "驾校统一编号")
    private String inscode;

    /** 驾校名称 */
    @Excel(name = "驾校名称")
    private String schoolName;

    /** 学员编号	统一编号 */
    @Excel(name = "学员编号	统一编号")
    private String stunum;

    /** 学员名称 */
    @Excel(name = "学员名称")
    private String studentName;

    /** 发证培训机构编号	统一编号 */
    @Excel(name = "发证培训机构编号	统一编号")
    private String autinscode;

    /** 结业证书编号	省级道路运输管理机构统一编号 */
    @Excel(name = "结业证书编号	省级道路运输管理机构统一编号")
    private String gracertnum;

    /** 结业证书发放日期	YYYYMMDD */
    @Excel(name = "结业证书发放日期	YYYYMMDD")
    private String grantdate;

    /** 结业证书PDF文件ID */
    @Excel(name = "结业证书PDF文件ID")
    private String pdfid;

    /** 培训机构电子签章数据 */
    @Excel(name = "培训机构电子签章数据")
    private String esignature;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deletedAt;


    /* 学生性别 */
    private Integer sex;

    /* 证件号 */
    private String idcard;

    /* 培训车型 */
    private String traintype;

    /** 管辖机构ID */
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    @TableField(exist = false)
    private String district;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Long getJurid() {
        return jurid;
    }

    public void setJurid(Long jurid) {
        this.jurid = jurid;
    }

    public List<Long> getJurids() {
        return jurids;
    }

    public void setJurids(List<Long> jurids) {
        this.jurids = jurids;
    }

    public List<Long> getSchoolids() {
        return schoolids;
    }

    public void setSchoolids(List<Long> schoolids) {
        this.schoolids = schoolids;
    }

    public String getJurname() {
        return jurname;
    }

    public void setJurname(String jurname) {
        this.jurname = jurname;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public String getTraintype() {
        return traintype;
    }

    public void setTraintype(String traintype) {
        this.traintype = traintype;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setInscode(String inscode)
    {
        this.inscode = inscode;
    }

    public String getInscode()
    {
        return inscode;
    }
    public void setSchoolName(String schoolName)
    {
        this.schoolName = schoolName;
    }

    public String getSchoolName()
    {
        return schoolName;
    }
    public void setStunum(String stunum)
    {
        this.stunum = stunum;
    }

    public String getStunum()
    {
        return stunum;
    }
    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public String getStudentName()
    {
        return studentName;
    }
    public void setAutinscode(String autinscode)
    {
        this.autinscode = autinscode;
    }

    public String getAutinscode()
    {
        return autinscode;
    }
    public void setGracertnum(String gracertnum)
    {
        this.gracertnum = gracertnum;
    }

    public String getGracertnum()
    {
        return gracertnum;
    }
    public void setGrantdate(String grantdate)
    {
        this.grantdate = grantdate;
    }

    public String getGrantdate()
    {
        return grantdate;
    }
    public void setPdfid(String pdfid)
    {
        this.pdfid = pdfid;
    }

    public String getPdfid()
    {
        return pdfid;
    }
    public void setEsignature(String esignature)
    {
        this.esignature = esignature;
    }

    public String getEsignature()
    {
        return esignature;
    }
    public void setDeletedAt(Date deletedAt)
    {
        this.deletedAt = deletedAt;
    }

    public Date getDeletedAt()
    {
        return deletedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("inscode", getInscode())
                .append("schoolName", getSchoolName())
                .append("stunum", getStunum())
                .append("studentName", getStudentName())
                .append("autinscode", getAutinscode())
                .append("gracertnum", getGracertnum())
                .append("grantdate", getGrantdate())
                .append("pdfid", getPdfid())
                .append("esignature", getEsignature())
                .append("createTime", getCreateTime())
                .append("createBy", getCreateBy())
                .append("updateTime", getUpdateTime())
                .append("updateBy", getUpdateBy())
                .append("deletedAt", getDeletedAt())
                .append("sex", getSex())
                .append("idcard", getIdcard())
                .append("traintype", getTraintype())
                .toString();
    }
}

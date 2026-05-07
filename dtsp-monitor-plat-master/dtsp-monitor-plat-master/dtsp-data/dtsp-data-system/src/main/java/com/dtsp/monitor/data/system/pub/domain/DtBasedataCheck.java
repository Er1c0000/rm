package com.dtsp.monitor.data.system.pub.domain;

import java.time.LocalDateTime;
import java.util.Date;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 驾校基础信息审核对象 dt_basedata_check
 * 
 * @author sh
 * @date 2024-07-09
 */
public class DtBasedataCheck extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 驾校统一编号 */
    @Excel(name = "驾校统一编号")
    private String inscode;

    /** 审核对象id */
    private Integer objId;

    @Excel(name = "编号")
    private String objnum;

    @Excel(name = "名称")
    private String objname;
    /** 审核结果 */
    @Excel(name = "审核结果",readConverterExp = "1=审核成功,2=审核不通过")
    private Integer checkResult;

    /** 备案类型 1=学员信息,2=培训机构信息,3=教练员,4=设备,5=教练车,6=安全员,7=考核员,8=收费标准,9=训练场地,10=银行账户,11=结业,12=班编,13=车辆转入,14=教练员转入*/
    @Excel(name = "备案类型",readConverterExp = "1=学员信息,2=培训机构信息,3=教练员,4=设备,5=教练车,6=安全员,7=考核员,8=收费标准,9=训练场地,10=银行账户,11=结业,12=班编,13=车辆转入,14=教练员转入")
    private Long checkType;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    public String getObjnum() {
        return objnum;
    }

    public void setObjnum(String objnum) {
        this.objnum = objnum;
    }

    public String getObjname() {
        return objname;
    }

    public void setObjname(String objname) {
        this.objname = objname;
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
    public void setObjId(Integer objId)
    {
        this.objId = objId;
    }

    public Integer getObjId()
    {
        return objId;
    }
    public void setCheckResult(Integer checkResult)
    {
        this.checkResult = checkResult;
    }

    public Integer getCheckResult()
    {
        return checkResult;
    }
    public void setCheckType(Long checkType) 
    {
        this.checkType = checkType;
    }

    public Long getCheckType() 
    {
        return checkType;
    }
    public void setCreatedAt(LocalDateTime createdAt)
    {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt)
    {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getUpdatedAt()
    {
        return updatedAt;
    }
    public void setDeletedAt(LocalDateTime deletedAt)
    {
        this.deletedAt = deletedAt;
    }

    public LocalDateTime getDeletedAt()
    {
        return deletedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("inscode", getInscode())
            .append("objId", getObjId())
            .append("checkResult", getCheckResult())
            .append("checkType", getCheckType())
            .append("remark", getRemark())
            .append("createdAt", getCreatedAt())
            .append("updatedAt", getUpdatedAt())
            .append("deletedAt", getDeletedAt())
            .toString();
    }
}

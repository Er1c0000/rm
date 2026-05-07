package com.dtsp.monitor.data.system.pub.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 计时终端对象 dt_device
 * 
 * @author sh
 * @date 2024-06-25
 */
@TableName("dt_device")
public class DtDevice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Integer id;

    /** 终端编号	统一编号 */
    @Excel(name = "终端编号")
    private String devnum;

    /** 关联培训机构的统一编号 */
    @Excel(name = "机构编号")
    private String inscode;

    /** 关联培训机构的名称 */
    @Excel(name = "机构名称")
    private String schoolName;

    /** 计时终端类型	1:车载计程计时终端 2:课堂教学计时终端 3:模拟训练计时终端 */
    @Excel(name = "计时终端类型",readConverterExp = "	1=车载计程计时终端,2=课堂教学计时终端,3=模拟训练计时终端")
    private Integer termtype;

    /** 生产厂家 */
    @Excel(name = "生产厂家")
    private String vender;

    /** 终端型号 */
    @Excel(name = "终端型号")
    private String model;

    /** 终端IMEI号或设备MAC地址 */
    @Excel(name = "终端IMEI号或设备MAC地址")
    private String imei;

    /** 终端出厂序列号 */
    @Excel(name = "终端出厂序列号")
    private String sn;

    /** 终端证书 */
    @Excel(name = "终端证书")
    private String cert;

    /** 终端证书口令 */
    private String passwd;

    /** 终端绑定的车辆编号 */
    @Excel(name = "终端绑定的车辆编号")
    private String bindCarnum;

    /** 终端绑定的终端SIM卡号 */
    @Excel(name = "终端绑定的终端SIM卡号")
    private String bindSim;

    /** 终端绑定状态：0-待绑定；1-已绑定；2-已解绑； */
    @Excel(name = "绑定状态",readConverterExp = "0=待绑定,1=已绑定,2=已解绑")
    private Integer bindStatus;

    /** 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案 */
    @Excel(name = "备案状态",readConverterExp = "0=提交待备案,1=申请备案中,2=已备案,3=修改未备案,4=打回待重新备案")
    private Integer syncStatus;

    /** 审核状态：0-等待审核，1-审核通过， 2-审核不通过，3-修改待审核 */
    @Excel(name = "审核状态",readConverterExp = "0=等待审核,1=审核通过,2=审核不通过,3=修改待审核")
    private Integer checkStatus;

    /** 信息来源 1:驾校,2:计时首次提交,3:计时 */
    @Excel(name = "信息来源",readConverterExp = "1=驾校,2=计时首次提交,3=计时")
    private Integer sourceType;

    /** 注册时间（最近注册时间） */
    @Excel(name = "注册时间")
    private LocalDateTime registerTime;

    /** 0未注册 1已注册 2已注销 */
    @Excel(name = "状态",readConverterExp = "0=未注册,1=已注册,2=已注销")
    private Integer status;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 拉黑状态：dict_black_status 0未拉黑  1已拉黑 */
    @Excel(name = "拉黑状态",readConverterExp = "0=未拉黑,1=已拉黑")
    private Long blackStatus;

    /** delstatus  0-正常   1.删除*/
    @Excel(name = "删除状态",readConverterExp = "0=正常,1=删除")
    private Integer delstatus;

    @TableField(exist = false)
    private String[] ids;

    /** 管辖机构ID */
    @TableField(exist = false)
    private Long jurid;

    @TableField(exist = false)
    private List<Long> jurids;

    @TableField(exist = false)
    private List<Long> schoolids;

    /** 管辖机构名称 */
    @Excel(name = "管辖机构名称")
    @TableField(exist = false)
    private String jurname;


    /** 车架号 */
    @Excel(name = "车架号")
    @TableField(exist = false)
    private String franum;


    /** 车辆牌号 */
    @Excel(name = "车辆牌号")
    @TableField(exist = false)
    private String licnum;

    /** 备案时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime syncTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    @TableField(exist = false)
    private String district;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public LocalDateTime getSyncTime() {
        return syncTime;
    }

    public void setSyncTime(LocalDateTime syncTime) {
        this.syncTime = syncTime;
    }

    public LocalDateTime getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime) {
        this.checkTime = checkTime;
    }

    public List<Long> getSchoolids() {
        return schoolids;
    }

    public void setSchoolids(List<Long> schoolids) {
        this.schoolids = schoolids;
    }

    public String getFranum() {
        return franum;
    }

    public void setFranum(String franum) {
        this.franum = franum;
    }

    public String getLicnum() {
        return licnum;
    }

    public void setLicnum(String licnum) {
        this.licnum = licnum;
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

    public String getJurname() {
        return jurname;
    }

    public void setJurname(String jurname) {
        this.jurname = jurname;
    }

    public String[] getIds() {
        return ids;
    }

    public void setIds(String[] ids) {
        this.ids = ids;
    }
    public Integer getDelstatus() {
        return delstatus;
    }

    public void setDelstatus(Integer delstatus) {
        this.delstatus = delstatus;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDevnum(String devnum)
    {
        this.devnum = devnum;
    }

    public String getDevnum() 
    {
        return devnum;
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
    public void setTermtype(Integer termtype)
    {
        this.termtype = termtype;
    }

    public Integer getTermtype()
    {
        return termtype;
    }
    public void setVender(String vender) 
    {
        this.vender = vender;
    }

    public String getVender() 
    {
        return vender;
    }
    public void setModel(String model) 
    {
        this.model = model;
    }

    public String getModel() 
    {
        return model;
    }
    public void setImei(String imei) 
    {
        this.imei = imei;
    }

    public String getImei() 
    {
        return imei;
    }
    public void setSn(String sn) 
    {
        this.sn = sn;
    }

    public String getSn() 
    {
        return sn;
    }
    public void setCert(String cert) 
    {
        this.cert = cert;
    }

    public String getCert() 
    {
        return cert;
    }
    public void setPasswd(String passwd) 
    {
        this.passwd = passwd;
    }

    public String getPasswd() 
    {
        return passwd;
    }
    public void setBindCarnum(String bindCarnum) 
    {
        this.bindCarnum = bindCarnum;
    }

    public String getBindCarnum() 
    {
        return bindCarnum;
    }
    public void setBindSim(String bindSim) 
    {
        this.bindSim = bindSim;
    }

    public String getBindSim() 
    {
        return bindSim;
    }
    public void setBindStatus(Integer bindStatus)
    {
        this.bindStatus = bindStatus;
    }

    public Integer getBindStatus()
    {
        return bindStatus;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
    }

    public Integer getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Integer getSourceType() {
        return sourceType;
    }

    public void setSourceType(Integer sourceType) {
        this.sourceType = sourceType;
    }

    public LocalDateTime getRegisterTime() {
        return registerTime;
    }

    public void setRegisterTime(LocalDateTime registerTime) {
        this.registerTime = registerTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public void setBlackStatus(Long blackStatus)
    {
        this.blackStatus = blackStatus;
    }

    public Long getBlackStatus() 
    {
        return blackStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("devnum", getDevnum())
            .append("inscode", getInscode())
            .append("schoolName", getSchoolName())
            .append("termtype", getTermtype())
            .append("vender", getVender())
            .append("model", getModel())
            .append("imei", getImei())
            .append("sn", getSn())
            .append("cert", getCert())
            .append("passwd", getPasswd())
            .append("bindCarnum", getBindCarnum())
            .append("bindSim", getBindSim())
            .append("bindStatus", getBindStatus())
            .append("syncStatus", getSyncStatus())
            .append("checkStatus", getCheckStatus())
            .append("sourceType", getSourceType())
            .append("registerTime", getRegisterTime())
            .append("status", getStatus())
            .append("deletedAt", getDeletedAt())
            .append("blackStatus", getBlackStatus())
            .toString();
    }
}

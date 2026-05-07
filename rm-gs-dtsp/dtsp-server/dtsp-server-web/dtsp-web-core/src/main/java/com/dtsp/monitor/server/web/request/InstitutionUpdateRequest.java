package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class InstitutionUpdateRequest {

    @LengthValid(length = 16)
    @ApiModelProperty(value = "培训机构编号", required = true, example = "最大长度16")
    private String inscode;

    @NotBlank
    @LengthValid(length = 6)
    @ApiModelProperty(value = "区县行政区划代码", required = true, example = "最大长度6")
    private String district;

    @NotBlank
    @LengthValid(length = 256)
    @ApiModelProperty(value = "培训机构名称", required = true, example = "最大长度256")
    private String name;

    @NotBlank
    @LengthValid(length = 128)
    @ApiModelProperty(value = "培训机构简称", required = true, example = "最大长度128")
    private String shortname;

    @NotBlank
    @LengthValid(length = 12)
    @ApiModelProperty(value = "经营许可证编号", required = true, example = "最大长度12")
    private String licnum;
    /**
     * YYYYMMDD
     */
    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "经营许可日期", required = true, example = "最大长度64")
    private String licetime;

    @NotBlank
    @LengthValid(length = 15)
    @ApiModelProperty(value = "营业执照注册号", required = true, example = "最大长度15")
    private String business;

    @LengthValid(length = 18)
    @ApiModelProperty(value = "统一社会信用代码", required = false, example = "最大长度18")
    private String creditcode;

    @NotBlank
    @LengthValid(length = 512)
    @ApiModelProperty(value = "培训机构地址", required = true, example = "最大长度512")
    private String address;

    @NotBlank
    @LengthValid(length = 6)
    @ApiModelProperty(value = "邮政编码", required = true, example = "最大长度6")
    private String postcode;

    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "法人代表", required = true, example = "最大长度64")
    private String legal;

    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "联系人", required = true, example = "最大长度64")
    private String contact;

    @NotBlank
    @LengthValid(length = 32)
    @ApiModelProperty(value = "联系电话", required = true, example = "最大长度32")
    private String phone;

    @NotBlank
    @LengthValid(length = 64)
    @ApiModelProperty(value = "经营范围", required = true, example = "最大长度8")
    private String busiscope;

    @NotBlank
    @LengthValid(length = 8)
    @ApiModelProperty(value = "经营状态", required = true, example = "最大长度8")
    private String busistatus;
    /**
     * 1:一级
     * 2:二级
     * 3:三级
     */
    @NotBlank
    @LengthValid(length = 8)
    @ApiModelProperty(value = "分类等级", required = true, example = "最大长度8")
    private String level;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "教练员总数", required = true, example = "最大长度16")
    private Integer coachnumber;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "考核员总数", required = true, example = "最大长度16")
    private Integer grasupvnum;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "安全员总数", required = true, example = "最大长度16")
    private Integer safmngnum;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "教练车总数", required = true, example = "最大长度16")
    private Integer tracarnum;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "教室总面积", required = false, example = "最大长度16")
    private BigDecimal classroom;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "理论教室面积", required = false, example = "最大长度16")
    private BigDecimal thclassroom;

    @LengthValid(length = 16)
    @ApiModelProperty(value = "教练场总面积", required = true, example = "最大长度16")
    private BigDecimal praticefield;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortname() {
        return shortname;
    }

    public void setShortname(String shortname) {
        this.shortname = shortname;
    }

    public String getLicnum() {
        return licnum;
    }

    public void setLicnum(String licnum) {
        this.licnum = licnum;
    }

    public String getLicetime() {
        return licetime;
    }

    public void setLicetime(String licetime) {
        this.licetime = licetime;
    }

    public String getBusiness() {
        return business;
    }

    public void setBusiness(String business) {
        this.business = business;
    }

    public String getCreditcode() {
        return creditcode;
    }

    public void setCreditcode(String creditcode) {
        this.creditcode = creditcode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getLegal() {
        return legal;
    }

    public void setLegal(String legal) {
        this.legal = legal;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBusiscope() {
        return busiscope;
    }

    public void setBusiscope(String busiscope) {
        this.busiscope = busiscope;
    }

    public String getBusistatus() {
        return busistatus;
    }

    public void setBusistatus(String busistatus) {
        this.busistatus = busistatus;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Integer getCoachnumber() {
        return coachnumber;
    }

    public void setCoachnumber(Integer coachnumber) {
        this.coachnumber = coachnumber;
    }

    public Integer getGrasupvnum() {
        return grasupvnum;
    }

    public void setGrasupvnum(Integer grasupvnum) {
        this.grasupvnum = grasupvnum;
    }

    public Integer getSafmngnum() {
        return safmngnum;
    }

    public void setSafmngnum(Integer safmngnum) {
        this.safmngnum = safmngnum;
    }

    public Integer getTracarnum() {
        return tracarnum;
    }

    public void setTracarnum(Integer tracarnum) {
        this.tracarnum = tracarnum;
    }

    public BigDecimal getClassroom() {
        return classroom;
    }

    public void setClassroom(BigDecimal classroom) {
        this.classroom = classroom;
    }

    public BigDecimal getThclassroom() {
        return thclassroom;
    }

    public void setThclassroom(BigDecimal thclassroom) {
        this.thclassroom = thclassroom;
    }

    public BigDecimal getPraticefield() {
        return praticefield;
    }

    public void setPraticefield(BigDecimal praticefield) {
        this.praticefield = praticefield;
    }
}

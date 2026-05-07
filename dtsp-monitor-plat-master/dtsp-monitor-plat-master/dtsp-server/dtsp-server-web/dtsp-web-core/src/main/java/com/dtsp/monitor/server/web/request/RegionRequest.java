package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class RegionRequest {
    /**
     * 培训机构编号
     */
    @NotBlank
    @LengthValid(length = 16)
    @ApiModelProperty(value = "培训机构编号", required = true, example = "最大长度16")
    private String inscode;
    /**
     * 教学区域编号
     */
    @NotBlank
    @LengthValid(length = 4)
    @ApiModelProperty(value = "教学区域编号", required = true, example = "最大长度4")
    private String seq;
    /**
     * 教学区域名称
     */
    @ApiModelProperty(value = "教学区域名称", required = false, example = "最大长度256")
    private String name;
    /**
     * 教学区域地址
     */
    @NotBlank
    @LengthValid(length = 256)
    @ApiModelProperty(value = "教学区域地址", required = true, example = "最大长度256")
    private String address;
    /**
     * 教学区域面积
     */
    @ApiModelProperty(value = "教学区域面积", required = false, example = "最大长度6")
    private BigDecimal area;
    /**
     * 教学区域类型
     */
    @Min(1)
    @Max(2)
    @ApiModelProperty(value = "教学区域类型", required = false, example = "最大长度256")
    private Integer type;
    /**
     * 培训车型
     */
    @ApiModelProperty(value = "教学区域类型", required = false, example = "最大长度256")
    private String vehicletype;
    /**
     * 多边形坐标序列
     */
    @ApiModelProperty(value = "多边形坐标序列", required = false, example = "最大长度1024")
    private String polygon;
    /**
     * 可容纳车辆数
     */
    @ApiModelProperty(value = "可容纳车辆数", required = false, example = "最大长度6")
    private Integer totalvehnum;
    /**
     * 已投放车辆数
     */
    @ApiModelProperty(value = "已投放车辆数", required = false, example = "最大长度6")
    private Integer curvehnum;

    /**
     * 文件ID
     */
    @ApiModelProperty(value = "文件ID", required = false, example = "最大长度255")
    private String fileId;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getSeq() {
        return seq;
    }

    public void setSeq(String seq) {
        this.seq = seq;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(String vehicletype) {
        this.vehicletype = vehicletype;
    }

    public String getPolygon() {
        return polygon;
    }

    public void setPolygon(String polygon) {
        this.polygon = polygon;
    }

    public Integer getTotalvehnum() {
        return totalvehnum;
    }

    public void setTotalvehnum(Integer totalvehnum) {
        this.totalvehnum = totalvehnum;
    }

    public Integer getCurvehnum() {
        return curvehnum;
    }

    public void setCurvehnum(Integer curvehnum) {
        this.curvehnum = curvehnum;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }
}

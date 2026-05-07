package com.dtsp.monitor.server.web.request;

import com.dtsp.monitor.server.web.common.valid.LengthValid;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学员请求对象
 */
@Data
public class StudentRequest {
    /**
     * 驾培机构编号
     */
    @ApiModelProperty(required = true, example = "F16")
    private String inscode;
    /**
     * 学员编号
     */
    @ApiModelProperty(required = true, example = "F16")
    private String stunum;
    /**
     * 证件类型
     */
    @ApiModelProperty(required = true, example = "V4")
    private String cardtype;
    /**
     * 证件号
     */
    @ApiModelProperty(required = true, example = "V128")
    private String idcard;
    /**
     * 国籍
     */
    @ApiModelProperty(required = true, example = "V128")
    private String nationality;
    /**
     * 姓名
     */
    @ApiModelProperty(required = true, example = "V64")
    private String name;
    /**
     * 性别
     */
    @ApiModelProperty(required = true, example = "V4")
    private String sex;
    /**
     * 手机号码
     */
    @ApiModelProperty(required = true, example = "V32")
    private String phone;
    /**
     * 联系地址
     */
    @ApiModelProperty(required = false, example = "V256")
    private String address;
    /**
     * 照片文件ID
     */
    @ApiModelProperty(required = true, example = "V16")
    private Long photo;
    /**
     * 准许文件照片文件ID
     */
    @ApiModelProperty(required = false, example = "V16")
    private Long photo1;
    /**
     * 指纹图片ID
     */
    @ApiModelProperty(required = false, example = "V16")
    private Long fingerprint;
    /**
     * 业务类型
     */
    @ApiModelProperty(required = true, example = "V4")
    private String busitype;
    /**
     * 驾驶证号
     */
    @ApiModelProperty(required = false, example = "V128")
    private String drilicnum;
    /**
     * 驾驶证初领日期
     */
    @ApiModelProperty(required = false, example = "V64")
    private String fstdrilicdate;
    /**
     * 原准驾车型
     */
    @ApiModelProperty(required = false, example = "V8")
    private String perdritype;
    /**
     * 培训车型
     */
    @ApiModelProperty(required = true, example = "V8")
    private String traintype;
    /**
     * 报名时间
     */
    @ApiModelProperty(required = true, example = "V64")
    private String applydate;
    /**
     * 报名订单编号
     */
    @ApiModelProperty(required = true, example = "V128")
    private String contractno;
    /**
     * 学员卡类型
     */
    @ApiModelProperty(required = false, example = "V4")
    private String Ocardtype;
    /**
     * 学员卡号码
     */
    @ApiModelProperty(required = false, example = "V64")
    private String Ocardpid;
    /**
     * 学员卡状态
     */
    @ApiModelProperty(required = false, example = "V4")
    private String Ocardstu;
    /**
     * 是否外省学员
     */
    @ApiModelProperty(required = true, example = "V1")
    private String isotherprovince;
    /**
     * 开班日期
     */
    @ApiModelProperty(required = false, example = "V64")
    @JsonProperty("Openingdate")
    private String openingdate;
}

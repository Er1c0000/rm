package top.rangming.nrv.module.nrv.admin.controller.admin.adl.vehicle.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 营运车辆信息新增/修改 Request VO")
@Data
public class AdlVehicleSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7418")
    private Long id;

    @Schema(description = "车辆号牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车辆号牌不能为空")
    private String plateNo;

    @Schema(description = "车牌颜色")
    private String plateColor;

    @Schema(description = "公司名称", example = "芋艿")
    private String companyName;

    @Schema(description = "绑定驾驶员姓名", example = "赵六")
    private String driverName;

    @Schema(description = "经营范围")
    private String businessScope;

    @Schema(description = "车辆品牌")
    private String brand;

    @Schema(description = "车辆型号")
    private String model;

    @Schema(description = "车辆燃料类型", example = "2")
    private String fuelType;

    @Schema(description = "运输证字号")
    private String transportCertNo;

    @Schema(description = "车辆运输证发证机构")
    private String transportCertOrg;

    @Schema(description = "初次发证日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate firstIssueDate;

    @Schema(description = "有效起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;

    @Schema(description = "有效截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    @Schema(description = "注册地行政区划代码")
    private Integer regionCode;

    @Schema(description = "车辆所有人")
    private String owner;

    @Schema(description = "车身颜色")
    private String bodyColor;

    @Schema(description = "发动机号")
    private String engineNo;

    @Schema(description = "车辆VIN码")
    private String vin;

    @Schema(description = "车辆注册日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registerDate;

    @Schema(description = "发动机排量")
    private String displacement;

    @Schema(description = "核定载客数")
    private String seats;

    @Schema(description = "车辆检修状态（0正常 1需检修）", example = "2")
    private Boolean inspectStatus;

    @Schema(description = "最近一次年检时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate lastAnnualInspect;

    @Schema(description = "车辆下次年检时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate nextAnnualInspect;

    @Schema(description = "车辆年度审验状态（0正常 1异常）", example = "1")
    private Boolean annualStatus;

    @Schema(description = "发票打印设备序列号")
    private String invoiceDeviceSn;

    @Schema(description = "卫星定位装置品牌")
    private String gpsBrand;

    @Schema(description = "卫星定位装置型号")
    private String gpsModel;

    @Schema(description = "卫星定位装置IMEI码")
    private String gpsImei;

    @Schema(description = "卫星定位装置安装时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate gpsInstallTime;

    @Schema(description = "营运车辆照片URL", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0正常 1停用）不能为空")
    private Integer status;

}
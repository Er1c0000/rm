package top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 网约车驾驶员基本信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DriverInfoRespVO {

    @Schema(description = "从业人员id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11280")
    @ExcelProperty("从业人员id")
    private Long id;

    @Schema(description = "公司标识", example = "17121")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "公司名称", example = "滴滴")
    @ExcelProperty("公司简称")
    private String companyName;

    @Schema(description = "机动车驾驶员姓名", example = "李四")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "驾驶员手机号")
    @ExcelProperty("驾驶员手机号")
    private String driverPhone;

    @Schema(description = "驾驶员性别")
    @ExcelProperty("驾驶员性别")
    private String driverGender;

    @Schema(description = "网络预约出租汽车驾驶员资格证号")
    @ExcelProperty("网络预约出租汽车驾驶员资格证号")
    private String certificateNo;

    private String licenseId;

}
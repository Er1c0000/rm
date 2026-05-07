package top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 平台车辆品牌统计分析月 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadBaseVehicleBrandInfoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12621")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "统计时间月")
    @ExcelProperty("统计时间月")
    private Long showDate;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "许可类型（2、所有车辆，4、许可车辆，7、未许可车辆）", example = "1")
    @ExcelProperty("许可类型（2、所有车辆，4、许可车辆，7、未许可车辆）")
    private Integer type;

    @Schema(description = "所属公司", example = "2232")
    @ExcelProperty("所属公司")
    private String companyId;

    @Schema(description = "车辆品牌名称", example = "王五")
    @ExcelProperty("车辆品牌名称")
    private String brandName;

    @Schema(description = "车辆品牌数量", example = "18225")
    @ExcelProperty("车辆品牌数量")
    private Integer brandCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
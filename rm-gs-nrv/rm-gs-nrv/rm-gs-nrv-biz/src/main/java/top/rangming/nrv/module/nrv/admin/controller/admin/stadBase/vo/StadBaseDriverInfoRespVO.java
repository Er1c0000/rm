package top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 平台驾驶员统计分析月 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadBaseDriverInfoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "17515")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "统计时间月")
    @ExcelProperty("统计时间月")
    private Long showDate;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "许可类型（3、所有驾驶员，5、许可驾驶员，8，未许可驾驶员）", example = "1")
    @ExcelProperty("许可类型（3、所有驾驶员，5、许可驾驶员，8，未许可驾驶员）")
    private Integer type;

    @Schema(description = "所属公司", example = "24964")
    @ExcelProperty("所属公司")
    private String companyId;

    @Schema(description = "年龄大于等于18小于等于24数量", example = "29423")
    @ExcelProperty("年龄大于等于18小于等于24数量")
    private Integer age1824Count;

    @Schema(description = "年龄大于等于25小于等于34数量", example = "27995")
    @ExcelProperty("年龄大于等于25小于等于34数量")
    private Integer age2534Count;

    @Schema(description = "年龄大于等于35小于等于44数量", example = "9500")
    @ExcelProperty("年龄大于等于35小于等于44数量")
    private Integer age3544Count;

    @Schema(description = "年龄大于等于45小于等于54数量", example = "31115")
    @ExcelProperty("年龄大于等于45小于等于54数量")
    private Integer age4554Count;

    @Schema(description = "年龄大于等于55数量", example = "21689")
    @ExcelProperty("年龄大于等于55数量")
    private Integer age55Count;

    @Schema(description = "巡游车数量", example = "28624")
    @ExcelProperty("巡游车数量")
    private Integer taxiCount;

    @Schema(description = "非巡游车数量", example = "20152")
    @ExcelProperty("非巡游车数量")
    private Integer noTaxiCount;

    @Schema(description = "男性数量", example = "32429")
    @ExcelProperty("男性数量")
    private Integer sexManCount;

    @Schema(description = "女性数量", example = "13773")
    @ExcelProperty("女性数量")
    private Integer sexWomanCount;

    @Schema(description = "驾驶员数量", example = "8914")
    @ExcelProperty("驾驶员数量")
    private Integer driverCount;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
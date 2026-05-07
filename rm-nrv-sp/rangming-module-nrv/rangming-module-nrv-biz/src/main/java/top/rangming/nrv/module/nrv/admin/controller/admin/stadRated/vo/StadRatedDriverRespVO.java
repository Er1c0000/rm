package top.rangming.nrv.module.nrv.admin.controller.admin.stadRated.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 驾驶员信誉信息统计 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadRatedDriverRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "586")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "公司标识", example = "2375")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "机动车驾驶证编号", example = "19980")
    @ExcelProperty("机动车驾驶证编号")
    private String licenseId;

    @Schema(description = "服务质量信誉等级")
    @ExcelProperty("服务质量信誉等级")
    private Integer level;

    @Schema(description = "服务质量信誉考核日期")
    @ExcelProperty("服务质量信誉考核日期")
    private Long testDate;

    @Schema(description = "服务质量信誉考核机构")
    @ExcelProperty("服务质量信誉考核机构")
    private String testDepartment;

    @Schema(description = "预留字段")
    @ExcelProperty("预留字段")
    private String reserved;

    @Schema(description = "数据库插入时间")
    @ExcelProperty("数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据库更新时间")
    @ExcelProperty("数据库更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "公司名称", example = "李四")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "上车位置行政区划编号")
    @ExcelProperty("上车位置行政区划编号")
    private Integer onArea;

    @Schema(description = "机动车驾驶员姓名", example = "赵六")
    @ExcelProperty("机动车驾驶员姓名")
    private String driverName;

    @Schema(description = "驾驶员资格证号")
    @ExcelProperty("驾驶员资格证号")
    private String certificateNo;

}
package top.rangming.dt.module.dt.controller.admin.car.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 车辆信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarSelectRespVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12310")
    @ExcelProperty("自增id")
    private Integer id;

    @Schema(description = "车辆牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车辆牌号")
    private String licnum;
}

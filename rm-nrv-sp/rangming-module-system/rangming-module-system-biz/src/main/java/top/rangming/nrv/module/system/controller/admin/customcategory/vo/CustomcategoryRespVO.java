package top.rangming.nrv.module.system.controller.admin.customcategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import top.rangming.nrv.framework.excel.core.annotations.DictFormat;
import top.rangming.nrv.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 系统自定义分类 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CustomcategoryRespVO {

    @Schema(description = "自定义分类编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("自定义分类编号")
    private Long id;

    @Schema(description = "系统业务表编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "系统业务表编号", converter = DictConvert.class)
    @DictFormat("system_service_table") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer serviceTableId;

    @Schema(description = "分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "支付方式")
    @ExcelProperty("分类名称")
    private String name;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
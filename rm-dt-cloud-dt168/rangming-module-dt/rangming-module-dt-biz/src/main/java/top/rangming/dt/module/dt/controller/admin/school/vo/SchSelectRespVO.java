package top.rangming.dt.module.dt.controller.admin.school.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 培训机构表，即驾校 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SchSelectRespVO {
    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14178")
    @ExcelProperty("自增id")
    private Integer id;

    @Schema(description = "培训机构名称/填写名称全称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("培训机构名称/填写名称全称")
    private String schoolname;
}

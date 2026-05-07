package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import com.alibaba.excel.annotation.*;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 网约车平台公司信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyInfoRespVO {

    @ExcelProperty("公司名称")
    @Schema(description = "公司名称", example = "芋艿")
    private String companyName;

    @ExcelProperty("公司标识")
    @Schema(description = "公司标识", example = "16457")
    private String companyId;

    @ExcelProperty("统一社会信用代码")
    @Schema(description = "统一社会信用代码")
    private String identifier;

    @ExcelProperty("经营范围")
    @Schema(description = "经营范围")
    private String businessScope;

    @ExcelProperty("注册地行政区划代码")
    @Schema(description = "注册地行政区划代码")
    private Integer address;

    @ExcelProperty("通讯地址")
    @Schema(description = "通讯地址")
    private String contactAddress;

    @ExcelProperty("经营业户经济类型")
    @Schema(description = "经营业户经济类型", example = "2")
    private String economicType;

    @ExcelProperty("注册资本")
    @Schema(description = "注册资本")
    private String regCapital;

    @ExcelProperty("法人代表姓名")
    @Schema(description = "LegalName", example = "王五")
    private String legalName;

    @ExcelProperty("法人代表身份证号")
    @Schema(description = "法人代表身份证号", example = "3564")
    private String legalId;

    @ExcelProperty("法人代表电话")
    @Schema(description = "法人代表电话")
    private String legalPhone;

    @ExcelProperty("法人代表身份证扫描件文件编号")
    @Schema(description = "法人代表身份证扫描件文件编号")
    private String legalPhoto;

    @ExcelProperty("状态")
    @Schema(description = "状态")
    private Integer state;

    @ExcelProperty("操作标识")
    @Schema(description = "操作标识")
    private Integer flag;

    @ExcelProperty("保留字段")
    @Schema(description = "保留字段")
    private String reserved;

    @ExcelProperty("公司简称")
    @Schema(description = "公司简称")
    private String companyNameAlias;

    @ExcelProperty("数据库插入时间")
    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @ExcelProperty("数据更新时间")
    @Schema(description = "数据更新时间")
    private LocalDateTime modifyTime;

    @ExcelProperty("更新时间")
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @ExcelProperty("是否许可")
    @Schema(description = "是否许可(1许可、2未许可)")
    private Integer isAllow;

    private String regionName;

}
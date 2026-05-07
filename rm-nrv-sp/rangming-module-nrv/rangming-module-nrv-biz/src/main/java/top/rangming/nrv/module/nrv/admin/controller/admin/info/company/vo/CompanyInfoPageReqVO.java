package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import top.rangming.nrv.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import java.util.List;

import static top.rangming.nrv.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 网约车平台公司信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyInfoPageReqVO extends PageParam {

    @Schema(description = "公司名称", example = "芋艿")
    private String companyName;

    @Schema(description = "公司标识", example = "16457")
    private String companyId;

    @Schema(description = "统一社会信用代码")
    private String identifier;

    @Schema(description = "经营范围")
    private String businessScope;

    @Schema(description = "注册地行政区划代码")
    private Integer address;

    @Schema(description = "通讯地址")
    private String contactAddress;

    @Schema(description = "经营业户经济类型", example = "2")
    private String economicType;

    @Schema(description = "注册资本")
    private String regCapital;

    @Schema(description = "LegalName", example = "王五")
    private String legalName;

    @Schema(description = "法人代表身份证号", example = "3564")
    private String legalId;

    @Schema(description = "法人代表电话")
    private String legalPhone;

    @Schema(description = "法人代表身份证扫描件文件编号")
    private String legalPhoto;

    @Schema(description = "状态")
    private Integer state;

    @Schema(description = "操作标识")
    private Integer flag;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "公司简称")
    private String companyNameAlias;

    @Schema(description = "数据库插入时间")
    private LocalDateTime insertTime;

    @Schema(description = "数据更新时间")
    private LocalDateTime modifyTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "是否许可(1许可、2未许可)")
    private Integer isAllow;

    private String regionName;

    private List<Integer> regionCodes;

}
package top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 24小时订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StadOperatePayDayOrder24hRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20846")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "统计时间月")
    @ExcelProperty("统计时间月")
    private Long showDate;

    @Schema(description = "所属地区")
    @ExcelProperty("所属地区")
    private String address;

    @Schema(description = "公司标识", example = "21656")
    @ExcelProperty("公司标识")
    private String companyId;

    @Schema(description = "0点到1点订单量")
    @ExcelProperty("0点到1点订单量")
    private Integer ordertime01;

    @Schema(description = "1点到2点订单量")
    @ExcelProperty("1点到2点订单量")
    private Integer ordertime12;

    @Schema(description = "2点到3点订单量")
    @ExcelProperty("2点到3点订单量")
    private Integer ordertime23;

    @Schema(description = "3点到4点订单量")
    @ExcelProperty("3点到4点订单量")
    private Integer ordertime34;

    @Schema(description = "4点到5点订单量")
    @ExcelProperty("4点到5点订单量")
    private Integer ordertime45;

    @Schema(description = "5点到6点订单量")
    @ExcelProperty("5点到6点订单量")
    private Integer ordertime56;

    @Schema(description = "6点到7点订单量")
    @ExcelProperty("6点到7点订单量")
    private Integer ordertime67;

    @Schema(description = "7点到8点订单量")
    @ExcelProperty("7点到8点订单量")
    private Integer ordertime78;

    @Schema(description = "8点到9点订单量")
    @ExcelProperty("8点到9点订单量")
    private Integer ordertime89;

    @Schema(description = "9点到10点订单量")
    @ExcelProperty("9点到10点订单量")
    private Integer ordertime910;

    @Schema(description = "10点到11点订单量")
    @ExcelProperty("10点到11点订单量")
    private Integer ordertime1011;

    @Schema(description = "11点到12点订单量")
    @ExcelProperty("11点到12点订单量")
    private Integer ordertime1112;

    @Schema(description = "12点到13点订单量")
    @ExcelProperty("12点到13点订单量")
    private Integer ordertime1213;

    @Schema(description = "13点到14点订单量")
    @ExcelProperty("13点到14点订单量")
    private Integer ordertime1314;

    @Schema(description = "14点到15点订单量")
    @ExcelProperty("14点到15点订单量")
    private Integer ordertime1415;

    @Schema(description = "15点到16点订单量")
    @ExcelProperty("15点到16点订单量")
    private Integer ordertime1516;

    @Schema(description = "16点到17点订单量")
    @ExcelProperty("16点到17点订单量")
    private Integer ordertime1617;

    @Schema(description = "17点到18点订单量")
    @ExcelProperty("17点到18点订单量")
    private Integer ordertime1718;

    @Schema(description = "18点到19点订单量")
    @ExcelProperty("18点到19点订单量")
    private Integer ordertime1819;

    @Schema(description = "19点到20点订单量")
    @ExcelProperty("19点到20点订单量")
    private Integer ordertime1920;

    @Schema(description = "20点到21点订单量")
    @ExcelProperty("20点到21点订单量")
    private Integer ordertime2021;

    @Schema(description = "21点到22点订单量")
    @ExcelProperty("21点到22点订单量")
    private Integer ordertime2122;

    @Schema(description = "22点到23点订单量")
    @ExcelProperty("22点到23点订单量")
    private Integer ordertime2223;

    @Schema(description = "23点到24点订单量")
    @ExcelProperty("23点到24点订单量")
    private Integer ordertime2324;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
package top.rangming.dt.module.dt.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 计时终端 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeviceRespVO {

    @Schema(description = "自增id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15351")
    @ExcelProperty("自增id")
    private Integer id;

    @Schema(description = "终端编号	统一编号")
    @ExcelProperty("终端编号	统一编号")
    private String devnum;

    @Schema(description = "关联培训机构的统一编号")
    @ExcelProperty("关联培训机构的统一编号")
    private String inscode;

    @Schema(description = "关联培训机构的名称", example = "李四")
    @ExcelProperty("关联培训机构的名称")
    private String schoolName;

    @Schema(description = "计时终端类型	1:车载计程计时终端 2:课堂教学计时终端 3:模拟训练计时终端", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("计时终端类型	1:车载计程计时终端 2:课堂教学计时终端 3:模拟训练计时终端")
    private Integer termtype;

    @Schema(description = "生产厂家")
    @ExcelProperty("生产厂家")
    private String vender;

    @Schema(description = "终端型号")
    @ExcelProperty("终端型号")
    private String model;

    @Schema(description = "终端IMEI号或设备MAC地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("终端IMEI号或设备MAC地址")
    private String imei;

    @Schema(description = "终端出厂序列号")
    @ExcelProperty("终端出厂序列号")
    private String sn;

    @Schema(description = "公钥")
    @ExcelProperty("公钥")
    private String publicCert;

    @Schema(description = "私钥")
    @ExcelProperty("私钥")
    private String privateCert;

    @Schema(description = "终端证书")
    @ExcelProperty("终端证书")
    private String cert;

    @Schema(description = "终端证书口令")
    @ExcelProperty("终端证书口令")
    private String passwd;

    @Schema(description = "终端绑定的车辆编号")
    @ExcelProperty("终端绑定的车辆编号")
    private String bindCarnum;

    @Schema(description = "终端绑定的终端SIM卡号")
    @ExcelProperty("终端绑定的终端SIM卡号")
    private String bindSim;

    @Schema(description = "终端绑定状态：0-待绑定；1-已绑定；2-已解绑；", example = "1")
    @ExcelProperty("终端绑定状态：0-待绑定；1-已绑定；2-已解绑；")
    private Integer bindStatus;

    @Schema(description = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案")
    private Integer syncStatus;

    @Schema(description = "审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核")
    private Integer checkStatus;

    @Schema(description = "信息来源 1:驾校,2:计时首次提交,3:计时", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("信息来源 1:驾校,2:计时首次提交,3:计时")
    private Integer sourceType;

    @Schema(description = "注册时间（最近注册时间）")
    @ExcelProperty("注册时间（最近注册时间）")
    private LocalDateTime registerTime;

    @Schema(description = "0未注册 1已注册 2已注销", example = "1")
    @ExcelProperty("0未注册 1已注册 2已注销")
    private Integer status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "更新人")
    @ExcelProperty("更新人")
    private String updater;

    @Schema(description = "删除时间")
    @ExcelProperty("删除时间")
    private LocalDateTime deletedAt;

    @Schema(description = "拉黑状态：dict_black_status 0未拉黑  1已拉黑", example = "2")
    @ExcelProperty("拉黑状态：dict_black_status 0未拉黑  1已拉黑")
    private Integer blackStatus;

    @Schema(description = "删除状态:delstatus  0-正常   1.删除", example = "1")
    @ExcelProperty("删除状态:delstatus  0-正常   1.删除")
    private Integer delstatus;

    @Schema(description = "备案时间")
    @ExcelProperty("备案时间")
    private LocalDateTime syncTime;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    private LocalDateTime checkTime;

    @Schema(description = "固件版本号")
    @ExcelProperty("固件版本号")
    private String version;

    @Schema(description = "激活状态（已激活、未激活）", example = "2")
    @ExcelProperty("激活状态（已激活、未激活）")
    private String activationStatus;

    @Schema(description = "首次激活时间")
    @ExcelProperty("首次激活时间")
    private LocalDateTime firstActivationTime;

    @Schema(description = "ICCID", example = "29323")
    @ExcelProperty("ICCID")
    private String iccid;

    @Schema(description = "SIM卡ID", example = "16605")
    @ExcelProperty("SIM卡ID")
    private String simId;

}
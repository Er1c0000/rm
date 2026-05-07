package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 删除订单统计新增/修改 Request VO")
@Data
public class StadOrderCancelSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30228")
    private Long id;

    @Schema(description = "公司标识", example = "24617")
    private String companyId;

    @Schema(description = "上车地点行政区划代码")
    private Integer address;

    @Schema(description = "订单编号", example = "8764")
    private String orderId;

    @Schema(description = "订单时间")
    private Long orderTime;

    @Schema(description = "订单撤销时间")
    private Long cancelTime;

    @Schema(description = "撤销发起方")
    private String operator;

    @Schema(description = "撤销类型代码")
    private String cancelTypeCode;

    @Schema(description = "撤销或违约原因", example = "不好")
    private String cancelReason;

    @Schema(description = "保留字段")
    private String reserved;

    @Schema(description = "数据插入时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "数据插入时间不能为空")
    private LocalDateTime insertTime;

    @Schema(description = "公司名称", example = "张三")
    private String companyName;

    @Schema(description = "机动车驾驶员标识", example = "509")
    private String licenseId;

    @Schema(description = "机动车驾驶员姓名", example = "赵六")
    private String driverName;

    @Schema(description = "营运证号")
    private String certificate;

    @Schema(description = "车牌")
    private String vehicleNo;

}
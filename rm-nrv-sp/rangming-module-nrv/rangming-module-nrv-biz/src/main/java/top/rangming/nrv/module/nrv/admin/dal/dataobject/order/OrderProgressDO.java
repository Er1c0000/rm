package top.rangming.nrv.module.nrv.admin.dal.dataobject.order;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
@TableName("order_progress") // 对应具体表名
public class OrderProgressDO {

    @TableId("order_id")
    private String orderId; // 订单编号

    @TableField("address")
    private Integer address; // 发起地行政区划代码(order_create)

    @TableField("company_id")
    private String companyId; // 公司标识（order_create）

    @TableField("order_time")
    private Long orderTime; // 订单发起时间（order_create）

    @TableField("depart_time")
    private Long departTime; // 预计用车时间（order_create）

    @TableField("departure")
    private String departure; // 预计出发地点详细地址（order_create）

    @TableField("destination")
    private String destination; // 预计目的地（order_create）

    @TableField("license_id")
    private String licenseId; // 机动车驾驶证号（operate_depart）

    @TableField("vehicle_no")
    private String vehicleNo; // 车辆号牌(operate_depart)

    @TableField("dep_time")
    private Long depTime; // 上车时间（operate_depart）

    @TableField("dest_time")
    private Long destTime; // 下车时间（operate_arrive）

    @TableField("is_order_create")
    private Integer isOrderCreate; // 是否订单创建（1是0否）

    @TableField("is_order_match")
    private Integer isOrderMatch; // 是否订单匹配（1是0否）

    @TableField("is_order_cancel")
    private Integer isOrderCancel; // 是否订单取消（1是0否）

    @TableField("is_operate_depart")
    private Integer isOperateDepart; // 是否经营出发（1是0否）

    @TableField("is_operate_arrive")
    private Integer isOperateArrive; // 是否经营到达（1是0否）

    @TableField("is_operate_pay")
    private Integer isOperatePay; // 是否经营支付（1是0否）

    @TableField("reserved")
    private String reserved; // 预留字段

    @TableField("reserved1")
    private String reserved1; // 预留字段2
}


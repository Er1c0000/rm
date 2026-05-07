package top.rangming.nrv.module.nrv.admin.dal.dataobject.operate;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.util.Date;

@Data
@TableName("operate_pay")
@TenantIgnore
public class OperatePayDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String companyId;
    private String orderId;
    private Integer onArea;
    private String driverName;
    private String licenseId;
    private String fareType;
    private String vehicleNo;
    private Long bookDepTime;
    private Integer waitTime;
    private Long depLongitude;
    private Long depLatitude;
    private String depArea;
    private Long depTime;
    private Long destLongitude;
    private Long destLatitude;
    private String destArea;
    private Long destTime;
    private String bookModel;
    private String model;
    private Float driveMile;
    private Integer driveTime;
    private Float waitMile;
    private Float factPrice;
    private Float price;
    private Float cashPrice;
    private String lineName;
    private Float linePrice;
    private String posName;
    private Float posPrice;
    private Float benfitPrice;
    private Float bookTip;
    private Float passengerTip;
    private Float peakUpPrice;
    private Float nightUpPrice;
    private Float farUpPrice;
    private Float otherUpPrice;
    private String payState;
    private Long payTime;
    private Long orderMatchTime;
    private String invoiceStatus;
    private String reserved;
    private Date insertTime;
}
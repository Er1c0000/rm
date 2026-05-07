package top.rangming.nrv.module.nrv.admin.dal.dataobject.passengercomplaint;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 乘客投诉信息 DO
 *
 * @author adminRm01
 */
@TableName("rated_passenger_complaint")
@Data
@TenantIgnore
public class PassengerComplaintDO{

    /**
     * 投诉ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 订单号
     */
    private String orderId;
    /**
     * 投诉时间
     */
    private Long complaintTime;
    /**
     * 投诉内容
     */
    private String detail;
    /**
     * 处理结果
     */
    private String result;
    /**
     * 乘客满意度反馈：0 未反馈（default） ,1 满意，2 基本满意， 3不满意
     */
    private Integer status;
    /**
     * 投诉途径：0 企业应用 ,1 服务平台
     */
    private Integer way;
    /**
     * 处理时间
     */
    private Long handleTime;
    /**
     * 保留字段
     */
    private String reserved;
    /**
     * 数据库插入时间
     */
    private LocalDateTime insertTime;
    /**
     * 数据库更新时间
     */
    private LocalDateTime modifyTime;
    /**
     * 上车位置行政区划编号
     */
    private Integer onArea;
    /**
     * 机动车驾驶证号
     */
    private String licenseId;
    /**
     * 驾驶员姓名
     */
    private String driverName;
    /**
     * 车牌号
     */
    private String vehicleNo;

    @TableField(exist = false)
    private String driverPhone;

    @TableField(exist = false)
    private String companyNameAlias;

}
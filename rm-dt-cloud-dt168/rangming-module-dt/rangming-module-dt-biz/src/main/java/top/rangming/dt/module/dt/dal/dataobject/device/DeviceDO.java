package top.rangming.dt.module.dt.dal.dataobject.device;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.dt.framework.mybatis.core.dataobject.BaseDO;
import top.rangming.dt.framework.tenant.core.aop.TenantIgnore;

/**
 * 计时终端 DO
 *
 * @author KB
 */
@TableName("dt_timing_device")
@KeySequence("dt_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DeviceDO extends BaseDO {

    /**
     * 自增id
     */
    @TableId
    private Integer id;
    /**
     * 终端编号	统一编号
     */
    private String devnum;
    /**
     * 关联培训机构的统一编号
     */
    private String inscode;
    /**
     * 关联培训机构的名称
     */
    private String schoolName;
    /**
     * 计时终端类型	1:车载计程计时终端 2:课堂教学计时终端 3:模拟训练计时终端
     */
    private Integer termtype;
    /**
     * 生产厂家
     */
    private String vender;
    /**
     * 终端型号
     */
    private String model;
    /**
     * 终端IMEI号或设备MAC地址
     */
    private String imei;
    /**
     * 终端出厂序列号
     */
    private String sn;
    /**
     * 公钥
     */
    private String publicCert;
    /**
     * 私钥
     */
    private String privateCert;
    /**
     * 终端证书
     */
    private String cert;
    /**
     * 终端证书口令
     */
    private String passwd;
    /**
     * 终端绑定的车辆编号
     */
    private String bindCarnum;
    /**
     * 终端绑定的终端SIM卡号
     */
    private String bindSim;
    /**
     * 终端绑定状态：0-待绑定；1-已绑定；2-已解绑；
     */
    private Integer bindStatus;
    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    private Integer syncStatus;
    /**
     * 审核状态：0-等待审核，1-审核通过， 2-审核失败，3-修改待审核
     */
    private Integer checkStatus;
    /**
     * 信息来源 1:驾校,2:计时首次提交,3:计时
     */
    private Integer sourceType;
    /**
     * 注册时间（最近注册时间）
     */
    private LocalDateTime registerTime;
    /**
     * 0未注册 1已注册 2已注销
     */
    private Integer status;
    /**
     * 删除时间
     */
    private LocalDateTime deletedAt;
    /**
     * 拉黑状态：dict_black_status 0未拉黑  1已拉黑
     */
    private Integer blackStatus;
    /**
     * 删除状态:delstatus  0-正常   1.删除
     */
    private Integer delstatus;
    /**
     * 备案时间
     */
    private LocalDateTime syncTime;
    /**
     * 审核时间
     */
    private LocalDateTime checkTime;
    /**
     * 固件版本号
     */
    private String version;
    /**
     * 激活状态（已激活、未激活）
     */
    private String activationStatus;
    /**
     * 首次激活时间
     */
    private LocalDateTime firstActivationTime;
    /**
     * ICCID
     */
    private String iccid;
    /**
     * SIM卡ID
     */
    private String simId;

}
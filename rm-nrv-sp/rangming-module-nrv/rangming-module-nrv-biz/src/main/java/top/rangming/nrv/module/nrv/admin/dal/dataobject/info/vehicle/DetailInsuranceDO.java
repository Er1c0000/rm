package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

/**
 * 网约车车辆保险信息 DO
 *
 * @author adminRm01
 */
@TableName("base_info_vehicle_insurance")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailInsuranceDO {

    /**
     * 保险信息Id
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 车牌号码
     */
    private String vehicleNo;
    /**
     * 保险公司名称
     */
    private String insurCom;
    /**
     * 保险号
     */
    private String insurNum;
    /**
     * 保险类型
     */
    private String insurType;
    /**
     * 保险金额
     */
    private Double insurCount;
    /**
     * 保险生效时间
     */
    private Long insurEff;
    /**
     * 保险到期时间
     */
    private Long insurExp;
    /**
     * 操作标识（1：新增，2：更新，3：删除）
     */
    private Integer flag;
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

}
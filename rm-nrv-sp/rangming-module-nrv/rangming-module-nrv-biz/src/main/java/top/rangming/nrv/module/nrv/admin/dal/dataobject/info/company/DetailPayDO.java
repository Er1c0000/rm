package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

/**
 * 网约车平台公司支付信息 DO
 *
 * @author rena
 */
@TableName("base_info_company_pay")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailPayDO{

    /**
     * 支付ID
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 银行或者非银行支付机构名称
     */
    private String payName;
    /**
     * 非银行支付机构支付业务许可证编号
     */
    private String payId;
    /**
     * 支付业务类型
     */
    private String payType;
    /**
     * 业务覆盖范围
     */
    private String payScope;
    /**
     * 备付金存管银行
     */
    private String prepareBank;
    /**
     * 结算周期
     */
    private Integer countDate;
    /**
     * 状态（0：有效，1：失效）
     */
    private Integer state;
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
package top.rangming.nrv.module.nrv.admin.controller.admin.info.company.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 网约车平台公司支付信息 VO
 *
 * @author rena
 */
@Data
public class DetailPayVO{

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

}
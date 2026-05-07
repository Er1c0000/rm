package top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

/**
 * 总公司简 DO
 *
 * @author rena
 */
@TableName("base_info_company_simple")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailSimpleDO{

    /**
     * 简表ID
     */
    @TableId
    private Long id;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * 公司简称
     */
    private String companyNameAlias;
    /**
     * 统一社会信用代码
     */
    private String identifier;
    /**
     * 公司名称
     */
    private String matchName;

}

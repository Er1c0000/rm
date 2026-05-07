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
 * 网约车平台公司经营许可信息 DO
 *
 * @author rena
 */
@TableName("base_info_company_permit")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailPermitDO {

    /**
     * 许可ID
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 许可地行政区划代码
     */
    private Integer address;
    /**
     * 网络预约出租汽车经营许可证号
     */
    private String certificate;
    /**
     * 经营区域
     */
    private String operationArea;
    /**
     * 公司名称
     */
    private String ownerName;
    /**
     * 发证机构名称
     */
    private String organization;
    /**
     * 有效期起
     */
    private Long startDate;
    /**
     * 有效期止
     */
    private Long stopDate;
    /**
     * 初次发证日期
     */
    private Long certifyDate;
    /**
     * 证照状态
     */
    private String state;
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
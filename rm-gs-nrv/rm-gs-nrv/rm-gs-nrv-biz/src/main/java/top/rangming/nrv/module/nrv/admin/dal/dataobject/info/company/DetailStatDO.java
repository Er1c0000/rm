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
 * 网约车平台公司营运规模信息 DO
 *
 * @author rena
 */
@TableName("base_info_company_stat")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailStatDO {

    /**
     * 规模ID
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    /**
     * 平台注册网约车数量
     */
    private Integer vehicleNum;
    /**
     * 平台注册驾驶员数量
     */
    private Integer driverNum;
    /**
     * 操作标识（1：新增，2：更新，3：删除））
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
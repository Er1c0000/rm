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
 * 网约车车辆里程信息 DO
 *
 * @author adminRm01
 */
@TableName("base_info_vehicle_total_mile")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class DetailMileDO {

    /**
     * 里程信息Id
     */
    @TableId
    private Long id;
    /**
     * 公司标识
     */
    private String companyId;
    private String companyName;//需要联表

    /**
     * 注册地行政区划代码
     */
    private Integer address;
    /**
     * 车牌号码
     */
    private String vehicleNo;
    /**
     * 行驶总里程
     */
    private Double totalMile;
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
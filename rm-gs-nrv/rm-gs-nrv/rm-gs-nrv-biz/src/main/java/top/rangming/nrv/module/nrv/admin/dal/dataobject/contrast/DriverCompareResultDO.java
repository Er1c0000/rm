package top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast;

import com.baomidou.dynamic.datasource.annotation.DS;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;

/**
 * 司机信息比对结果 DO
 *
 * @author adminRm01
 */
@DS("nrvgs")
@TableName("nrv_driver_compare_result")
@KeySequence("nrv_driver_compare_result_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverCompareResultDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 驾驶证号
     */
    private String licenseNo;
    /**
     * 出发 id
     */
    private Long departId;
    /**
     * 订单号
     */
    private String orderId;
    /**
     * 比对结果（0 一致，1 不一致，2 部分缺失，3 异常）
     */
    private Integer resultCode;
    /**
     * 差异详情，存字段和值，方便前端展示
     */
    private String diffDetail;

    private Integer area;

}
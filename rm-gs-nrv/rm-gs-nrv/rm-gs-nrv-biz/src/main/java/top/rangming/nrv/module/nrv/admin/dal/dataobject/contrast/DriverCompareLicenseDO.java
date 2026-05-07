package top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import top.rangming.nrv.framework.mybatis.core.dataobject.BaseDO;

import java.time.LocalDateTime;

/**
 * 司机有无资格证统计 DO
 *
 * @author 让明开发
 */
@DS("nrvgs")
@TableName("nrv_driver_compare_license")
@KeySequence("nrv_driver_compare_license_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverCompareLicenseDO extends BaseDO {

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
     * 司机姓名
     */
    private String driverName;
    /**
     * 比对结果（0 一致，1 不一致，2 静态缺失（有营运无许可），3 动态缺失（有许可无运营））
     */
    private Integer resultCode;
    /**
     * 是否有资格证
     */
    private Boolean hasQualification;

    private LocalDateTime updateTime;

    @TableField(exist = false)
    private String updateTimeStr;

}
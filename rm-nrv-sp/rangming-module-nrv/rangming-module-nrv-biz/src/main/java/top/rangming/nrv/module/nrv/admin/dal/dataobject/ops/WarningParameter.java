package top.rangming.nrv.module.nrv.admin.dal.dataobject.ops;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import org.checkerframework.checker.units.qual.A;

import java.util.Date;

@Data
@TableName("t_ops_warning_parameter")
public class WarningParameter extends Model<WarningParameter> {

    @TableId(
            value = "id",
            type = IdType.AUTO
    )
    private Long id;
    private Integer type;
    @TableField("interval_time")
    private Integer intervalTime;
    @TableField("start_date")
    private Long startDate;
    @TableField("end_date")
    private Long endDate;
    @TableField("start_time")
    private String startTime;
    @TableField("end_time")
    private String endTime;
    private String name;
    private Double limits;
    @TableField("area_id")
    private Long areaId;
    @TableField("create_time")
    private Date createTime;
    @TableField("update_time")
    private Date updateTime;
    private String reserved;
}

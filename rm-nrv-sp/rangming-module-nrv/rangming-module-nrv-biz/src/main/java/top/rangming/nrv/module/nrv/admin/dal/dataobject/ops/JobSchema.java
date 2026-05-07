package top.rangming.nrv.module.nrv.admin.dal.dataobject.ops;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("t_ops_job_schema")
public class JobSchema extends Model<JobSchema> {

    @TableId(
            value = "id",
            type = IdType.AUTO
    )
    private Long id;
    @TableField("job_group")
    private String jobGroup;
    @TableField("job_name")
    private String jobName;
    @TableField("trigger_group")
    private String triggerGroup;
    @TableField("trigger_name")
    private String triggerName;
    private String cron;
    @TableField("job_class")
    private String jobClass;
    @TableField("parameter_id")
    private Long parameterId;
    @TableField("parameter_type")
    private Integer parameterType;
    @TableField("area_id")
    private Long areaId;
    @TableField("create_time")
    private Date createTime;
    @TableField("update_time")
    private Date updateTime;
    private String reserved;
    private String reserved2;
    private String reserved3;
}
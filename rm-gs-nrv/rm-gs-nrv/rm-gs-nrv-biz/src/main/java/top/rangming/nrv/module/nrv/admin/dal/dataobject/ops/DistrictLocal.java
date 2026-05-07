package top.rangming.nrv.module.nrv.admin.dal.dataobject.ops;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;

@Data
@TableName("t_sys_district_local")
public class DistrictLocal extends Model<DistrictLocal> {

    @TableId(
            value = "id",
            type = IdType.AUTO
    )
    private Integer id;
    @TableField("code")
    private String code;
    @TableField("name")
    private String name;
    @TableField("supid")
    private Integer supid;
    @TableField("type")
    private Integer type;
    @TableField("child_code")
    private String childCode;

}

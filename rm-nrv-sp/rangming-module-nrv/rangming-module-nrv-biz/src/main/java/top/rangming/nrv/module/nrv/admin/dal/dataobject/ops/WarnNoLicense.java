package top.rangming.nrv.module.nrv.admin.dal.dataobject.ops;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;

import java.util.Date;

@TableName("t_ops_warn_no_license")
@Data
public class WarnNoLicense extends Model<WarnNoLicense> {

    @TableId(
            value = "id",
            type = IdType.AUTO
    )
    private Long id;
    private Integer type;
    @TableField("warn_time")
    private Long warnTime;
    @TableField("company_id")
    private String companyId;
    @TableField("order_id")
    private String orderId;
    @TableField("vehicle_no")
    private String vehicleNo;
    @TableField("license_id")
    private String licenseId;
    @TableField("create_time")
    private Date createTime;
    private String reserved;
    private Integer reserved2;
    private String reserved3;

//    protected Serializable pkVal() {
//        return this.id;
//    }
}
package top.rangming.nrv.module.nrv.admin.dal.dataobject.operate;

import lombok.Data;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import java.time.LocalDateTime;

@Data
@TenantIgnore
public class OperateArriveDO {
    private Long id;                  // id bigint
    private String companyId;         // company_id varchar(32)
    private Integer address;          // address int
    private String orderId;           // order_id varchar(32)
    private Long destLongitude;       // dest_longitude bigint
    private Long destLatitude;        // dest_latitude bigint
    private Integer encrypt;          // encrypt int
    private Long destTime;            // dest_time bigint
    private Float driveMile;          // drive_mile float
    private Integer driveTime;        // drive_time int
    private String reserved;          // reserved varchar(256)
    private LocalDateTime insertTime; // insert_time datetime
    private String companyName;
    private String companyNameAlias;
}

package top.rangming.nrv.module.nrv.admin.dal.dataobject.order;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderMatchDO {
    private Long id;                  // id bigint
    private String companyId;         // company_id varchar(32)
    private String companyName;
    private String companyNameAlias;
    private Integer address;          // address int
    private String orderId;           // order_id varchar(32)
    private Long longitude;           // longitude bigint
    private Long latitude;            // latitude bigint
    private Integer encrypt;          // encrypt int
    private String licenseId;         // license_id varchar(32)
    private String driverPhone;       // driver_phone varchar(32)
    private String vehicleNo;         // vehicle_no varchar(32)
    private Long distributeTime;      // distribute_time bigint
    private String reserved;          // reserved varchar(256)
    private LocalDateTime insertTime; // insert_time datetime
}
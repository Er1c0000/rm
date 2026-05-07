package top.rangming.nrv.module.nrv.admin.dal.dataobject.order;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderCreateDO {
    private Long id;                  // id bigint
    private String companyId;         // company_id varchar(32)
    private String companyName;
    private String companyNameAlias;
    private Integer address;          // address int
    private String orderId;           // order_id varchar(32)
    private Long departTime;          // depart_time bigint
    private Long orderTime;           // order_time bigint
    private String passengerNote;     // passenger_note varchar(256)
    private String departure;         // departure varchar(256)
    private Long depLongitude;        // dep_longitude bigint
    private Long depLatitude;         // dep_latitude bigint
    private String destination;       // destination varchar(256)
    private Long destLongitude;       // dest_longitude bigint
    private Long destLatitude;        // dest_latitude bigint
    private Integer encrypt;          // encrypt int
    private String fareType;          // fare_type varchar(32)
    private String reserved;          // reserved varchar(256)
    private LocalDateTime insertTime; // insert_time datetime
}

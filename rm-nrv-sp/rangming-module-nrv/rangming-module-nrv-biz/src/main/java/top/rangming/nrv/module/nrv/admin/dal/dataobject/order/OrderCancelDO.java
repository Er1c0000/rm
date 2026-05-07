package top.rangming.nrv.module.nrv.admin.dal.dataobject.order;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderCancelDO {
    private Long id;                  // id bigint
    private String companyId;         // company_id varchar(32)
    private String companyName;
    private String companyNameAlias;
    private Integer address;          // address int
    private String orderId;           // order_id varchar(32)
    private Long orderTime;           // order_time bigint
    private Long cancelTime;          // cancel_time bigint
    private String operator;          // operator varchar(32)
    private String cancelTypeCode;    // cancel_type_code varchar(32)
    private String cancelReason;      // cancel_reason varchar(256)
    private String reserved;          // reserved varchar(256)
    private LocalDateTime insertTime; // insert_time datetime
}
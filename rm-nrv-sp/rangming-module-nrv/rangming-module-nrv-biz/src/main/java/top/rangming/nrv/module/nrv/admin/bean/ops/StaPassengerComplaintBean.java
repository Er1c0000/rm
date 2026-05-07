package top.rangming.nrv.module.nrv.admin.bean.ops;


import lombok.Data;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;

import java.io.Serializable;

@Data
public class StaPassengerComplaintBean extends BaseQueryBean implements Serializable {

    private String orderId;
    private String licenseId;
    private Integer[] statuses;
    private Long startTime;
    private Long endTime;
    private String result;


}

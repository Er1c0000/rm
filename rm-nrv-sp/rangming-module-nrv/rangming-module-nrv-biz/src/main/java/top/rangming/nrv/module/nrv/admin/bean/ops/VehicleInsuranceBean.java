package top.rangming.nrv.module.nrv.admin.bean.ops;


import lombok.Data;
import top.rangming.nrv.module.nrv.admin.bean.base.QueryBean;

import java.io.Serializable;
import java.util.Date;

@Data
public class VehicleInsuranceBean extends QueryBean implements Serializable {

    private String vehicleId;
    private String insurNum;
    private String insurType;
    private String insurCom;
    private Date insurExpStart;
    private Date insurExpEnd;
    private Date warningDateStart;
    private Date warningDateEnd;

}

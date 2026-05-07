package top.rangming.nrv.module.nrv.admin.bean.ops;

import lombok.Data;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;

import java.io.Serializable;

@Data
public class InfoVehicleBean extends BaseQueryBean implements Serializable {

    private String certificateNo;
    private String vehicleNo;

}
package top.rangming.nrv.module.nrv.admin.bean.ops;

import lombok.Data;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;

import java.util.List;


@Data
public class VehicleCommonBean extends BaseQueryBean {

    private String procNo;
    private String id;
    private String vehicleNo;
    private List<Integer> states;
    private Integer ownerType;
    private Integer applyType;
    private String createTimeStart;
    private String createTimeEnd;
    private String updateTimeStart;
    private String updateTimeEnd;
    private Integer customerId;
    private Integer flag;
    private Integer userId;
    private List<Integer> roleIds;
    private String processState;
    private Integer companyType;
    private String licenseId;


}

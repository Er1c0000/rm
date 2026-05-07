package top.rangming.nrv.module.nrv.admin.bean.ops;


import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;

import java.util.Date;
import java.util.List;

@Data
public class PersonCommonBean extends BaseQueryBean {

    private List<Integer> states;
    private String procNo;
    private Integer taxiDriver;
    private String driverName;
    private String createUserId;
    private String licenseId;
    @DateTimeFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private Date createTimeStart;
    @DateTimeFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private Date createTimeEnd;
    @DateTimeFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private Date updateTimeStart;
    @DateTimeFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private Date updateTimeEnd;
    private Integer customerId;
    private Integer userId;
    private List<Integer> roleIds;
    private Integer companyType;
    private String trainingUnit;
    private String processState;
    private Integer flag;


}
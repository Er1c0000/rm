package top.rangming.nrv.module.nrv.admin.bean.ops;


import lombok.Data;
import top.rangming.nrv.module.nrv.admin.bean.base.QueryBean;

@Data
public class NoLicenseBean extends QueryBean {

    private Integer type;
    private String timeStart;
    private String timeEnd;
    private String tableName;

}
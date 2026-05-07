package top.rangming.nrv.module.nrv.admin.bean.ops;


import lombok.Data;
import top.rangming.nrv.module.nrv.admin.bean.base.BaseQueryBean;

@Data
public class DistrictQuery extends BaseQueryBean {

    private Integer id;
    private String code;
    private String name;
    private Integer supid;
    private Integer type;

}
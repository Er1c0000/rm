package top.rangming.nrv.module.nrv.admin.bean.ops;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class StadBean implements Serializable {

    private String address;
    private Integer platformType;
    private Long year;
    private Long monthDate;
    private Long showDate;
    private Long date;
    private List<String> dataCodes;
    private String tableName;
    private List<String> addressList;
    private String companyId;
    private Integer taskType = 1;
    private Integer allowType;
    private Integer dateType;
    private Integer dataType;
    private Integer days;
    private String excludeCompany;
    private String startDate;
    private String endDate;
    private Integer insertSize = 1000;
    private String sortField;
    private Integer dataLevel;
    private Integer isAreaMerge;
    private List<String> mergeAreas;
    private String mergeAreaCode;
    private List<String> mergeBeyondAreas;

    public static StadBean initStat(StadBean item) {
        StadBean bean = new StadBean();
        bean.address = item.address;
        bean.date = item.date;
        bean.showDate = item.showDate;
        bean.monthDate = item.monthDate;
        bean.dataCodes = item.dataCodes;
        bean.platformType = item.platformType;
        bean.isAreaMerge = item.isAreaMerge;
        bean.mergeAreaCode = item.mergeAreaCode;
        bean.mergeAreas = item.mergeAreas;
        bean.mergeBeyondAreas = item.mergeBeyondAreas;
        bean.tableName = item.tableName;
        bean.excludeCompany = item.excludeCompany;
        return bean;
    }
}
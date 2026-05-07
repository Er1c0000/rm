package com.dtsp.monitor.data.system.pub.Vo.student;


import lombok.Data;

@Data
public class DtStudentContractResponse {
    private Integer id;
    private String fileUrl;
    private String jurname;
    private String province;
    private String city;
    private String district;
    private String districtName;
    private String schoolname;
    private String avatar;
    private String stunum;
    private String studentName;
    private Integer sex;
    private Integer busitype;
    private String traintype;
    private Integer cardtype;
    private String idcard;
    private Integer status;
    private String applydate;
}

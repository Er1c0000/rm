package com.dtsp.monitor.server.web.request;

import lombok.Data;

@Data
public class SecurityguardRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 安全员编号
     */
    private String secunum;
    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     */
    private Integer sex;
    /**
     * 身份证号
     */
    private String idcard;
    /**
     * 手机号码
     */
    private String mobile;
    /**
     * 联系地址
     */
    private String address;
    /**
     * 照片文件ID
     */
    private Long photo;
    /**
     * 指纹图片ID
     */
    private Long fingerprint;
    /**
     * 驾驶证号
     */
    private String drilicence;
    /**
     * 驾驶证初领日期
     */
    private String fstdrilicdate;
    /**
     * 准驾车型
     */
    private String dripermitted;
    /**
     * 准教车型
     */
    private String teachpermitted;
    /**
     * 供职状态
     */
    private String employstatus;
    /**
     * 入职日期
     */
    private String hiredate;
    /**
     * 离职日期
     */
    private String leavedate;
}

package com.dtsp.monitor.data.system.pub.enums;

import org.apache.commons.lang3.StringUtils;

public enum FileTypes {
    /**
     * 学员头像
     */
    stuimg("10", "stuimg", "学员头像"),
    /**
     * 学员指纹
     */
    stufp("11", "stufp", "学员指纹"),
    /**
     * 教练员头像
     */
    coachimg("12", "coachimg", "教练员头像"),
    /**
     * 教练员指纹
     */
    coachfp("13", "coachfp", "教练员指纹"),
    /**
     * 歇业
     */
    examinerimg("14", "examinerimg", "考核员头像"),
    /**
     * 学员数据
     */
    examinerfp("15", "examinerfp", "考核员指纹"),
    /**
     * 学员数据
     */
    securityguardimg("16", "securityguardimg", "安全员头像"),
    /**
     * 学员数据
     */
    securityguardfg("17", "securityguardfg", "安全员指纹"),
    /**
     * 学员数据
     */
    vehimg("18", "vehimg", "教练车图片"),

    /**
     * 学员数据
     */
    outletsimg("19", "outletsimg", "招生点照片"),
    /**
     * 学员数据
     */
    occupationimg("20", "occupationimg", "资格证书图片"),
    /**
     * 学员数据
     */
    voiceprintimg("21", "voiceprintimg", "声纹文件"),
    /**
     * 学员数据
     */
    epdfimg("22", "epdfimg", "电子培训部分记录表PDF文件"),
    /**
     * 学员数据
     */
    onlineimg("23", "onlineimg", "网络远程学习过程照片"),
    /**
     * 学员数据
     */
    classroom("24", "classroom", "课堂教学过程照片"),
    /**
     * 学员数据
     */
    simulation("25", "simulation", "模拟教学过程照片"),
    /**
     * 视频文件
     */
    video("26", "video", "视频文件"),
    /**
     * 训练场地照片
     */
    regions("27", "regions", "训练场地照片"),
    /**
     * 机构logo照片
     */
    school("28", "school", "机构logo照片");

    private String code;

    private String type;

    private String msg;

    FileTypes(String code, String type, String msg) {
        this.code = code;
        this.type = type;
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public String getType() {
        return type;
    }

    public static String getCode1(String type) {
        if (StringUtils.isBlank(type)) {
            return null;
        }
        FileTypes[] all = FileTypes.values();
        for (FileTypes fileType : all) {
            if (StringUtils.equals(fileType.getType(), type)) {
                return fileType.getCode();
            }
        }
        return "99";
    }
}

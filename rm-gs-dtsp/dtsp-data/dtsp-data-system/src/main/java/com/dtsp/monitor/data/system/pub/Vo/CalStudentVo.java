package com.dtsp.monitor.data.system.pub.Vo;

public class CalStudentVo {
    /**
     * 区域
     */
    private String district;
    /**
     * 区域名称
     */
    private String districtName;

    /**
     * 统计数量
     */
    private int cnt = 0;
    /**
     * 结业数量
     */
    private int graCnt = 0;
    /**
     * 阶段一在培学员数
     */
    private int sub1Cnt = 0;
    /**
     * 阶段二/三在培学员数
     */
    private int sub23Cnt = 0;
    /**
     * 阶段四在培学员数
     */
    private int sub4Cnt = 0;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public int getCnt() {
        return cnt;
    }

    public void setCnt(int cnt) {
        this.cnt = cnt;
    }

    public int getGraCnt() {
        return graCnt;
    }

    public void setGraCnt(int graCnt) {
        this.graCnt = graCnt;
    }

    public int getSub1Cnt() {
        return sub1Cnt;
    }

    public void setSub1Cnt(int sub1Cnt) {
        this.sub1Cnt = sub1Cnt;
    }

    public int getSub23Cnt() {
        return sub23Cnt;
    }

    public void setSub23Cnt(int sub23Cnt) {
        this.sub23Cnt = sub23Cnt;
    }

    public int getSub4Cnt() {
        return sub4Cnt;
    }

    public void setSub4Cnt(int sub4Cnt) {
        this.sub4Cnt = sub4Cnt;
    }
}

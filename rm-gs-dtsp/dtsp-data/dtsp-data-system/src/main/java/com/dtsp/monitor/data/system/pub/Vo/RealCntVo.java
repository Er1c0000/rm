package com.dtsp.monitor.data.system.pub.Vo;

public class RealCntVo {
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
    private int cnt;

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
}

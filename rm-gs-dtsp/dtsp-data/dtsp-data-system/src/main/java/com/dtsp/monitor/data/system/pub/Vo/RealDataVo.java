package com.dtsp.monitor.data.system.pub.Vo;

public class RealDataVo {
    /**
     * 驾培机构总数（所）
     */
    private int schoolCnt;
    /**
     * 教练车总数（台）
     */
    private int carCnt;
    /**
     * 教练员总数（台）
     */
    private int coachCnt;

    private int regionCnt;

    /**
     * 今日新增学员数（人）
     */
    private int stuDayInc;
    /**
     * 今日结业学员数（人）
     */
    private int stuDayGra;

    /**
     * 本月新增学员数（人）
     */
    private int stuMonthInc;
    /**
     * 本月结业学员数（人）
     */
    private int stuMonthGra;

    /**
     * 本年新增学员数（人）
     */
    private int stuYearInc;
    /**
     * 本年结业学员数（人）
     */
    private int stuYearGra;


    public int getRegionCnt() {
        return regionCnt;
    }

    public void setRegionCnt(int regionCnt) {
        this.regionCnt = regionCnt;
    }

    public int getSchoolCnt() {
        return schoolCnt;
    }

    public void setSchoolCnt(int schoolCnt) {
        this.schoolCnt = schoolCnt;
    }

    public int getCoachCnt() {
        return coachCnt;
    }

    public void setCoachCnt(int coachCnt) {
        this.coachCnt = coachCnt;
    }

    public int getCarCnt() {
        return carCnt;
    }

    public void setCarCnt(int carCnt) {
        this.carCnt = carCnt;
    }

    public int getStuDayInc() {
        return stuDayInc;
    }

    public void setStuDayInc(int stuDayInc) {
        this.stuDayInc = stuDayInc;
    }

    public int getStuDayGra() {
        return stuDayGra;
    }

    public void setStuDayGra(int stuDayGra) {
        this.stuDayGra = stuDayGra;
    }

    public int getStuMonthInc() {
        return stuMonthInc;
    }

    public void setStuMonthInc(int stuMonthInc) {
        this.stuMonthInc = stuMonthInc;
    }

    public int getStuMonthGra() {
        return stuMonthGra;
    }

    public void setStuMonthGra(int stuMonthGra) {
        this.stuMonthGra = stuMonthGra;
    }

    public int getStuYearInc() {
        return stuYearInc;
    }

    public void setStuYearInc(int stuYearInc) {
        this.stuYearInc = stuYearInc;
    }

    public int getStuYearGra() {
        return stuYearGra;
    }

    public void setStuYearGra(int stuYearGra) {
        this.stuYearGra = stuYearGra;
    }
}

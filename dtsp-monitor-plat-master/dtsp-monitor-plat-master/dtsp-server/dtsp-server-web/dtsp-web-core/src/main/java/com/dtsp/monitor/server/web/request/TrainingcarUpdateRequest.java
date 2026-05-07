package com.dtsp.monitor.server.web.request;

public class TrainingcarUpdateRequest {
    /**
     * 培训机构编号
     */
    private String inscode;

    /**
     * 教练车编号
     */
    private String carnum;
    /**
     * 车架号
     */
    private String franum;
    /**
     * 发动机号
     */
    private String engnum;
    /**
     * 车辆牌号
     */
    private String licnum;
    /**
     * 车牌颜色
     */
    private String platecolor;
    /**
     * 照片文件ID
     */
    private Long photo;
    /**
     * 准许文件照片文件ID
     */
    private Long photo1;
    /**
     * 行驶证文件照片文件ID
     */
    private Long drilicenseprint;
    /**
     * 生产厂家
     */
    private String manufacture;
    /**
     * 车辆品牌
     */
    private String brand;
    /**
     * 车辆型号
     */
    private String model;
    /**
     * 培训车型
     */
    private String perdritype;
    /**
     * 购买日期
     */
    private String buydate;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getCarnum() {
        return carnum;
    }

    public void setCarnum(String carnum) {
        this.carnum = carnum;
    }

    public String getFranum() {
        return franum;
    }

    public void setFranum(String franum) {
        this.franum = franum;
    }

    public String getEngnum() {
        return engnum;
    }

    public void setEngnum(String engnum) {
        this.engnum = engnum;
    }

    public String getLicnum() {
        return licnum;
    }

    public void setLicnum(String licnum) {
        this.licnum = licnum;
    }

    public String getPlatecolor() {
        return platecolor;
    }

    public void setPlatecolor(String platecolor) {
        this.platecolor = platecolor;
    }

    public Long getPhoto() {
        return photo;
    }

    public void setPhoto(Long photo) {
        this.photo = photo;
    }

    public Long getPhoto1() {
        return photo1;
    }

    public void setPhoto1(Long photo1) {
        this.photo1 = photo1;
    }

    public Long getDrilicenseprint() {
        return drilicenseprint;
    }

    public void setDrilicenseprint(Long drilicenseprint) {
        this.drilicenseprint = drilicenseprint;
    }

    public String getManufacture() {
        return manufacture;
    }

    public void setManufacture(String manufacture) {
        this.manufacture = manufacture;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPerdritype() {
        return perdritype;
    }

    public void setPerdritype(String perdritype) {
        this.perdritype = perdritype;
    }

    public String getBuydate() {
        return buydate;
    }

    public void setBuydate(String buydate) {
        this.buydate = buydate;
    }
}

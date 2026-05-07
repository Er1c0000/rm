package com.dtsp.monitor.server.web.request;

public class ClassRecordRequest {
    /**
     * 培训机构编号
     */
    private String inscode;
    /**
     * 学员编号
     */
    private String stunum;
    /**
     * 教练员编号
     */
    private String coachnum;
    /**
     * 教练车编号
     */
    private String carnum;
    /**
     * 计时终端编号
     */
    private String simunum;
    /**
     * 平台编号
     */
    private String platnum;
    /**
     * 课程ID
     */
    private Long classid;
    /**
     * 电子教学日志编号
     */
    private String recnum;
    /**
     * 课程编码
     *  系统中的课程编码应采用10位数字码，由“1位课程方式码+2位培训车型码+1位培训部分码+2位培训项目码+4位数字码”组成，并符合以下规则：
     * a)课程方式码定义：1-实操，2-课堂教学，3-模拟器教学，4-远程教学；
     * b)培训车型码定义：00-无，01- A1，02-A2，03-A3，11-B1，12-B2，21-C1，22-C2，23-C3，24-C4，25-C5，31-D，32-E，33-F，41-M，42-N，43-P；
     * c)培训部分码定义：1-第一部分，2-第二部分，3-第三部分，4-第四部分；
     * d)培训项目码定义：01-法律、法规及道路交通信号，02-机动车基本知识，03-第一部分综合复习及考核，11-基础驾驶，12-场地驾驶，13-第二部分综合驾驶及考核，21-跟车行驶，22-变更车道，23-靠边停车，24-掉头，25-通过路口，26-通过人行横道，27-通过学校区域，28-通过公共汽车站，29-会车，30-超车，31-夜间驾驶，32-恶劣条件下的驾驶，33-山区道路驾驶，34-高速公路驾驶，35-行驶路线选择，36-第三部分综合驾驶及考核，41-安全、文明驾驶知识，42-危险源辨识知识，43-夜间和高速公路安全驾驶知识，44-恶劣气象和复杂道路条件下的安全驾驶知识，45-紧急情况应急处置知识，46-危险化学品知识，47-典型事故案例分析，48-第四部分综合复习及考核；
     * e)4位数字码预留，不使用时置“0”。
     */
    private String subjcode;
    /**
     * 签到照片
     */
    private String photo1;
    /**
     * 随机照片
     */
    private String photo2;
    /**
     * 签退照片
     */
    private String photo3;
    /**
     * 培训开始时间
     */
    private String starttime;
    /**
     * 培训结束时间
     */
    private String endtime;
    /**
     * 培训学时
     */
    private String duration;
    /**
     * 培训里程
     */
    private int mileage;
    /**
     * 培训平均速度
     */
    private int avevelocity;
    /**
     * 教练员点评
     */
    private int coacmt;
    /**
     * 总累计学时
     */
    private Long total;
    /**
     * 第一部分累计学时
     */
    private Long part1;
    /**
     * 第二部分累计学时
     */
    private Long part2;
    /**
     * 第三部分累计学时
     */
    private Long part3;
    /**
     * 第四部分累计学时
     */
    private Long part4;

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getCoachnum() {
        return coachnum;
    }

    public void setCoachnum(String coachnum) {
        this.coachnum = coachnum;
    }

    public String getCarnum() {
        return carnum;
    }

    public void setCarnum(String carnum) {
        this.carnum = carnum;
    }

    public String getSimunum() {
        return simunum;
    }

    public void setSimunum(String simunum) {
        this.simunum = simunum;
    }

    public String getPlatnum() {
        return platnum;
    }

    public void setPlatnum(String platnum) {
        this.platnum = platnum;
    }

    public Long getClassid() {
        return classid;
    }

    public void setClassid(Long classid) {
        this.classid = classid;
    }

    public String getRecnum() {
        return recnum;
    }

    public void setRecnum(String recnum) {
        this.recnum = recnum;
    }

    public String getSubjcode() {
        return subjcode;
    }

    public void setSubjcode(String subjcode) {
        this.subjcode = subjcode;
    }

    public String getPhoto1() {
        return photo1;
    }

    public void setPhoto1(String photo1) {
        this.photo1 = photo1;
    }

    public String getPhoto2() {
        return photo2;
    }

    public void setPhoto2(String photo2) {
        this.photo2 = photo2;
    }

    public String getPhoto3() {
        return photo3;
    }

    public void setPhoto3(String photo3) {
        this.photo3 = photo3;
    }

    public String getStarttime() {
        return starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public int getAvevelocity() {
        return avevelocity;
    }

    public void setAvevelocity(int avevelocity) {
        this.avevelocity = avevelocity;
    }

    public int getCoacmt() {
        return coacmt;
    }

    public void setCoacmt(int coacmt) {
        this.coacmt = coacmt;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getPart1() {
        return part1;
    }

    public void setPart1(Long part1) {
        this.part1 = part1;
    }

    public Long getPart2() {
        return part2;
    }

    public void setPart2(Long part2) {
        this.part2 = part2;
    }

    public Long getPart3() {
        return part3;
    }

    public void setPart3(Long part3) {
        this.part3 = part3;
    }

    public Long getPart4() {
        return part4;
    }

    public void setPart4(Long part4) {
        this.part4 = part4;
    }
}

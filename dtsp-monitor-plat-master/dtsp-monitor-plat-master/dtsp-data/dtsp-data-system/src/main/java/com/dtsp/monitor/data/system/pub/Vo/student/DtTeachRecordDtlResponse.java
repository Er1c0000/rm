package com.dtsp.monitor.data.system.pub.Vo.student;

import com.dtsp.monitor.base.common.annotation.Excel;

import java.math.BigDecimal;

public class DtTeachRecordDtlResponse {
    private Long id;
    private Integer subjectid;
    private String classId;
    private String inscode;
    private String schoolname;
    private String  stunum;
    private String coachName;
    private String licnum;
    private String recnum;
    private String studentName;
    private String starttime;
    private String endtime;
    private Long duration;
    private Long examValidtime;
    private Long reexamValidtime;
    private Long lastexamValidtime;
    private BigDecimal validMileage;
    private String sDuration;
    private String sExamValidtime;
    private String sReexamValidtime;
    private String sLastexamValidtime;
    private String reasonid;
    private String reasondesc;
    private Integer classCode;
    private Integer busiType;
    private String platname;
    private String photo1Url;
    private String photo2Url;
    private String photo3Url;
    private String mileage;
    private String trainDate;
    private String trainStage;

    private String subjcode;


    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public String getSubjcode() {
        return subjcode;
    }

    public void setSubjcode(String subjcode) {
        this.subjcode = subjcode;
    }

    /**
     * 总累计学时min
     */
    @Excel(name = "总累计学时(分钟)")
    private Long total;
    private String sTotal;

    /**
     * 第一部分累计学时min
     */
    @Excel(name = "第一部分累计学时(分钟)")
    private Long part1;
    private String sPart1;
    /**
     * 第二部分总累计学时min
     */
    @Excel(name = "第二部分累计学时(分钟)")
    private Long part2;
    private String sPart2;
    /**
     * 第三部分总累计学时min
     */
    @Excel(name = "第三部分累计学时(分钟)")
    private Long part3;
    private String sPart3;
    /**
     * 第四部分总累计学时min
     */
    @Excel(name = "第四部分累计学时(分钟)")
    private Long part4;
    private String sPart4;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSubjectid() {
        return subjectid;
    }

    public void setSubjectid(Integer subjectid) {
        this.subjectid = subjectid;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getSchoolname() {
        return schoolname;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public String getStunum() {
        return stunum;
    }

    public void setStunum(String stunum) {
        this.stunum = stunum;
    }

    public String getLicnum() {
        return licnum;
    }

    public void setLicnum(String licnum) {
        this.licnum = licnum;
    }

    public String getRecnum() {
        return recnum;
    }

    public void setRecnum(String recnum) {
        this.recnum = recnum;
    }

    public String getPhoto1Url() {
        return photo1Url;
    }

    public void setPhoto1Url(String photo1Url) {
        this.photo1Url = photo1Url;
    }

    public String getPhoto2Url() {
        return photo2Url;
    }

    public void setPhoto2Url(String photo2Url) {
        this.photo2Url = photo2Url;
    }

    public String getPhoto3Url() {
        return photo3Url;
    }

    public void setPhoto3Url(String photo3Url) {
        this.photo3Url = photo3Url;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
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

    public Long getDuration() {
        return duration;
    }

    public void setDuration(Long duration) {
        this.duration = duration;
    }

    public Long getExamValidtime() {
        return examValidtime;
    }

    public void setExamValidtime(Long examValidtime) {
        this.examValidtime = examValidtime;
    }

    public Long getReexamValidtime() {
        return reexamValidtime;
    }

    public void setReexamValidtime(Long reexamValidtime) {
        this.reexamValidtime = reexamValidtime;
    }

    public Long getLastexamValidtime() {
        return lastexamValidtime;
    }

    public void setLastexamValidtime(Long lastexamValidtime) {
        this.lastexamValidtime = lastexamValidtime;
    }

    public BigDecimal getValidMileage() {
        return validMileage;
    }

    public void setValidMileage(BigDecimal validMileage) {
        this.validMileage = validMileage;
    }

    public String getsDuration() {
        return sDuration;
    }

    public void setsDuration(String sDuration) {
        this.sDuration = sDuration;
    }

    public String getsExamValidtime() {
        return sExamValidtime;
    }

    public void setsExamValidtime(String sExamValidtime) {
        this.sExamValidtime = sExamValidtime;
    }

    public String getsReexamValidtime() {
        return sReexamValidtime;
    }

    public void setsReexamValidtime(String sReexamValidtime) {
        this.sReexamValidtime = sReexamValidtime;
    }

    public String getsLastexamValidtime() {
        return sLastexamValidtime;
    }

    public void setsLastexamValidtime(String sLastexamValidtime) {
        this.sLastexamValidtime = sLastexamValidtime;
    }

    public String getReasonid() {
        return reasonid;
    }

    public void setReasonid(String reasonid) {
        this.reasonid = reasonid;
    }

    public String getReasondesc() {
        return reasondesc;
    }

    public void setReasondesc(String reasondesc) {
        this.reasondesc = reasondesc;
    }

    public Integer getClassCode() {
        return classCode;
    }

    public void setClassCode(Integer classCode) {
        this.classCode = classCode;
    }

    public Integer getBusiType() {
        return busiType;
    }

    public void setBusiType(Integer busiType) {
        this.busiType = busiType;
    }

    public String getPlatname() {
        return platname;
    }

    public void setPlatname(String platname) {
        this.platname = platname;
    }

    public String getMileage() {
        return mileage;
    }

    public void setMileage(String mileage) {
        this.mileage = mileage;
    }

    public String getTrainDate() {
        return trainDate;
    }

    public void setTrainDate(String trainDate) {
        this.trainDate = trainDate;
    }

    public String getTrainStage() {
        return trainStage;
    }

    public void setTrainStage(String trainStage) {
        this.trainStage = trainStage;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public String getsTotal() {
        return sTotal;
    }

    public void setsTotal(String sTotal) {
        this.sTotal = sTotal;
    }

    public Long getPart1() {
        return part1;
    }

    public void setPart1(Long part1) {
        this.part1 = part1;
    }

    public String getsPart1() {
        return sPart1;
    }

    public void setsPart1(String sPart1) {
        this.sPart1 = sPart1;
    }

    public Long getPart2() {
        return part2;
    }

    public void setPart2(Long part2) {
        this.part2 = part2;
    }

    public String getsPart2() {
        return sPart2;
    }

    public void setsPart2(String sPart2) {
        this.sPart2 = sPart2;
    }

    public Long getPart3() {
        return part3;
    }

    public void setPart3(Long part3) {
        this.part3 = part3;
    }

    public String getsPart3() {
        return sPart3;
    }

    public void setsPart3(String sPart3) {
        this.sPart3 = sPart3;
    }

    public Long getPart4() {
        return part4;
    }

    public void setPart4(Long part4) {
        this.part4 = part4;
    }

    public String getsPart4() {
        return sPart4;
    }

    public void setsPart4(String sPart4) {
        this.sPart4 = sPart4;
    }
}

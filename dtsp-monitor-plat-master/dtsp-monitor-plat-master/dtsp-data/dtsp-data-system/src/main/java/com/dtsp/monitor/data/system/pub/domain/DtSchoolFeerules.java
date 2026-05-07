package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.annotation.Excel;
import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class DtSchoolFeerules extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    private Long id;
    /**
     * 驾校统一编号
     */
    @Excel(name = "驾校统一编号")
    private String inscode;

    /**
     * 驾校名称
     */
    @Excel(name = "驾校名称")
    private String schoolName;

    /**
     * 收费标准编号	以培训机构为单位计时平台顺序编号
     */
    @Excel(name = "收费标准编号	以培训机构为单位计时平台顺序编号")
    private String seq;

    /**
     * 培训车型	下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P
     */
    @Excel(name = "培训车型	下列编码可多选，以英文逗号分隔： A1,A2,A3,B1,B2,C1,C2,C3,C4,C5,D,E,F,M,N,P")
    private String vehicletype;

    /**
     * 培训模式	1:定时培训； 2:预约培训； 9:其他
     */
    @Excel(name = "培训模式	1:定时培训； 2:预约培训； 9:其他")
    private Integer trainningmode;

    /**
     * 培训部分及方式	1:第一部分集中教学； 2:第一部分网络教学； 3:第四部分集中教学； 4:第四部分网络教学； 5:模拟器教学； 6:第二部分普通教学； 7:第二部分智能教学； 8:第三部分普通教学； 9:第三部分智能教学； 99:所有教学方式
     */
    @Excel(name = "培训部分及方式	1:第一部分集中教学； 2:第一部分网络教学； 3:第四部分集中教学； 4:第四部分网络教学； 5:模拟器教学； 6:第二部分普通教学； 7:第二部分智能教学； 8:第三部分普通教学； 9:第三部分智能教学； 99:所有教学方式")
    private Integer subject;

    /**
     * 培训时段	1:普通时段； 2:高峰时段； 3:节假日时段； 9:所有时段
     */
    @Excel(name = "培训时段	1:普通时段； 2:高峰时段； 3:节假日时段； 9:所有时段")
    private Integer trainningtime;

    /**
     * 收费模式	1:一次性收费； 2:计时收费； 9:其他
     */
    @Excel(name = "收费模式	1:一次性收费； 2:计时收费； 9:其他")
    private Integer chargemode;

    /**
     * 付费模式	1:先学后付； 2:先付后学； 9:其他
     */
    @Excel(name = "付费模式	1:先学后付； 2:先付后学； 9:其他")
    private Integer paymode;

    /**
     * 服务内容	班型包含的其它服务
     */
    @Excel(name = "服务内容	班型包含的其它服务")
    private String service;

    /**
     * 金额	总价: chargemode=1时； 小时单价: chargemode=2时
     */
    @Excel(name = "金额	总价: chargemode=1时； 小时单价: chargemode=2时")
    private String price;

    /**
     * 学费 （监管用）
     */
    @Excel(name = "学费 ", readConverterExp = "监=管用")
    private String studyFee;

    /**
     * 考试费
     */
    @Excel(name = "考试费")
    private String examFee;

    /**
     * 材料费
     */
    @Excel(name = "材料费")
    private String materialFee;

    /**
     * 服务杂费
     */
    @Excel(name = "服务杂费")
    private String serviceFee;

    /**
     * 班型名称	具体的班级课程名称
     */
    @Excel(name = "班型名称	具体的班级课程名称")
    private String classcurr;

    /**
     * 排序
     */
    @Excel(name = "排序")
    private Integer sort;

    /**
     * 备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案
     */
    @Excel(name = "备案状态：0-提交待备案，1申请备案中 2-已备案，3-修改未备案，4-打回待重新备案")
    private Integer syncStatus;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deletedAt;

    /** 删除状态:delstatus  0-正常   1.删除 */
    @Excel(name = "删除状态:delstatus  0-正常   1.删除")
    private Integer delstatus;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInscode() {
        return inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getSeq() {
        return seq;
    }

    public void setSeq(String seq) {
        this.seq = seq;
    }

    public String getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(String vehicletype) {
        this.vehicletype = vehicletype;
    }

    public Integer getTrainningmode() {
        return trainningmode;
    }

    public void setTrainningmode(Integer trainningmode) {
        this.trainningmode = trainningmode;
    }

    public Integer getSubject() {
        return subject;
    }

    public void setSubject(Integer subject) {
        this.subject = subject;
    }

    public Integer getTrainningtime() {
        return trainningtime;
    }

    public void setTrainningtime(Integer trainningtime) {
        this.trainningtime = trainningtime;
    }

    public Integer getChargemode() {
        return chargemode;
    }

    public void setChargemode(Integer chargemode) {
        this.chargemode = chargemode;
    }

    public Integer getPaymode() {
        return paymode;
    }

    public void setPaymode(Integer paymode) {
        this.paymode = paymode;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getStudyFee() {
        return studyFee;
    }

    public void setStudyFee(String studyFee) {
        this.studyFee = studyFee;
    }

    public String getExamFee() {
        return examFee;
    }

    public void setExamFee(String examFee) {
        this.examFee = examFee;
    }

    public String getMaterialFee() {
        return materialFee;
    }

    public void setMaterialFee(String materialFee) {
        this.materialFee = materialFee;
    }

    public String getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(String serviceFee) {
        this.serviceFee = serviceFee;
    }

    public String getClasscurr() {
        return classcurr;
    }

    public void setClasscurr(String classcurr) {
        this.classcurr = classcurr;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public Integer getDelstatus() {
        return delstatus;
    }

    public void setDelstatus(Integer delstatus) {
        this.delstatus = delstatus;
    }
}

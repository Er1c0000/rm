package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:06
 * @Version 1.0
 */

@Message({"0x0900_0x0203"})
public class T8900_0900_time_up extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 515;
    private int msgAttr = 0;
    private int packetNo;
    private int dataLength;
    private String terminalNo;
    private String timeNo;
    private int upType;
    private String studentNo;
    private String coachNo;
    private int classId;
    private String addTime;
    private String classNum;
    private int status;
    private int speed;
    private int km;
    private T0200 t0200;

    public T8900_0900_time_up() {
    }

    public T8900_0900_time_up(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_time_up(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x0900".substring(2), 16), serialNo, mobileNo));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "透传消息类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 1,
            type = DataType.WORD,
            desc = "透传消息Id"
    )
    public int getMsgId() {
        return this.msgId;
    }

    public void setMsgId(int msgId) {
        this.msgId = msgId;
    }

    @Field(
            index = 3,
            type = DataType.WORD,
            desc = "扩展消息属性"
    )
    public int getMsgAttr() {
        return this.msgAttr;
    }

    public void setMsgAttr(int msgAttr) {
        this.msgAttr = msgAttr;
    }

    @Field(
            index = 5,
            type = DataType.WORD,
            desc = "驾培包序号"
    )
    public int getPacketNo() {
        return this.packetNo;
    }

    public void setPacketNo(int packetNo) {
        this.packetNo = packetNo;
    }

    @Field(
            index = 7,
            type = DataType.BYTES,
            length = 16,
            desc = "终端编号"
    )
    public String getTerminalNo() {
        return this.terminalNo;
    }

    public void setTerminalNo(String terminalNo) {
        this.terminalNo = terminalNo;
    }

    @Field(
            index = 23,
            type = DataType.DWORD,
            desc = "数据内容长度"
    )
    public int getDataLength() {
        return this.dataLength;
    }

    public void setDataLength(int dataLength) {
        this.dataLength = dataLength;
    }

    @Field(
            index = 27,
            type = DataType.BYTES,
            length = 26,
            desc = "学时记录编号"
    )
    public String getTimeNo() {
        return this.timeNo;
    }

    public void setTimeNo(String timeNo) {
        this.timeNo = timeNo;
    }

    @Field(
            index = 53,
            type = DataType.BYTE,
            desc = "上报类型"
    )
    public int getUpType() {
        return this.upType;
    }

    public void setUpType(int upType) {
        this.upType = upType;
    }

    @Field(
            index = 54,
            type = DataType.BYTES,
            length = 16,
            desc = "学员编号"
    )
    public String getStudentNo() {
        return this.studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    @Field(
            index = 70,
            type = DataType.BYTES,
            length = 16,
            desc = "教练编号"
    )
    public String getCoachNo() {
        return this.coachNo;
    }

    public void setCoachNo(String coachNo) {
        this.coachNo = coachNo;
    }

    @Field(
            index = 86,
            type = DataType.DWORD,
            desc = "课堂ID"
    )
    public int getClassId() {
        return this.classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    @Field(
            index = 90,
            type = DataType.BCD8421,
            length = 3,
            desc = "记录产生时间"
    )
    public String getAddTime() {
        return this.addTime;
    }

    public void setAddTime(String addTime) {
        this.addTime = addTime;
    }

    @Field(
            index = 93,
            type = DataType.BCD8421,
            length = 5,
            desc = "培训课程"
    )
    public String getClassNum() {
        return this.classNum;
    }

    public void setClassNum(String classNum) {
        this.classNum = classNum;
    }

    @Field(
            index = 98,
            type = DataType.BYTE,
            desc = "记录状态"
    )
    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Field(
            index = 99,
            type = DataType.WORD,
            desc = "最大速度"
    )
    public int getSpeed() {
        return this.speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Field(
            index = 101,
            type = DataType.WORD,
            desc = "里程"
    )
    public int getKm() {
        return this.km;
    }

    public void setKm(int km) {
        this.km = km;
    }

    @Field(
            index = 103,
            type = DataType.OBJ,
            desc = "基本GNSS数据包"
    )
    public T0200 getT0200() {
        return this.t0200;
    }

    public void setT0200(T0200 t0200) {
        this.t0200 = t0200;
    }
}


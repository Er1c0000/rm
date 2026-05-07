package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:04
 * @Version 1.0
 */

@Message({"0x0900_0x0202"})
public class T8900_0900_student_logout extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 514;
    private int msgAttr = 2;
    private int packetNo;
    private int dataLength;
    private String terminalNo;
    private String studentNo;
    private LocalDateTime dateTime;
    private int totalTime;
    private int totalKm;
    private int classId;
    private T0200 t0200;

    public T8900_0900_student_logout() {
    }

    public T8900_0900_student_logout(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_student_logout(int serialNo, String mobileNo) {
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
            index = 43,
            type = DataType.BCD8421,
            length = 6,
            desc = "登出时间"
    )
    public LocalDateTime getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Field(
            index = 49,
            type = DataType.WORD,
            desc = "学员该次登录总时间"
    )
    public int getTotalTime() {
        return this.totalTime;
    }

    public void setTotalTime(int totalTime) {
        this.totalTime = totalTime;
    }

    @Field(
            index = 51,
            type = DataType.WORD,
            desc = "学员该次登录总里程"
    )
    public int getTotalKm() {
        return this.totalKm;
    }

    public void setTotalKm(int totalKm) {
        this.totalKm = totalKm;
    }

    @Field(
            index = 53,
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
            index = 57,
            type = DataType.OBJ,
            length = 28,
            desc = "基本GNSS数据包"
    )
    public T0200 getT0200() {
        return this.t0200;
    }

    public void setT0200(T0200 t0200) {
        this.t0200 = t0200;
    }
}

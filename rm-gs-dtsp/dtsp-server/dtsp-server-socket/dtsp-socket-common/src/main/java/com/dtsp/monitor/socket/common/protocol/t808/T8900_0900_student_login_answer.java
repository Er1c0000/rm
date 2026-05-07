package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:04
 * @Version 1.0
 */

@Message({"0x8900_0x8201"})
public class T8900_0900_student_login_answer extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 33281;
    private int msgAttr = 0;
    private int packetNo;
    private int dataLength;
    private String terminalNo;
    private int loginResult;
    private String studentNo;
    private int totalClassNum;
    private int completedClassNum;
    private int totalKm;
    private int completedKm;
    private int isRead;
    private int addLength;
    private String addMsg;

    public T8900_0900_student_login_answer() {
    }

    public T8900_0900_student_login_answer(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x8900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_student_login_answer(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x8900".substring(2), 16), serialNo, mobileNo));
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
            type = DataType.BYTE,
            desc = "登录结果"
    )
    public int getLoginResult() {
        return this.loginResult;
    }

    public void setLoginResult(int loginResult) {
        this.loginResult = loginResult;
    }

    @Field(
            index = 28,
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
            index = 44,
            type = DataType.WORD,
            desc = "总培训学时"
    )
    public int getTotalClassNum() {
        return this.totalClassNum;
    }

    public void setTotalClassNum(int totalClassNum) {
        this.totalClassNum = totalClassNum;
    }

    @Field(
            index = 46,
            type = DataType.WORD,
            desc = "当前培训部分已完成学时"
    )
    public int getCompletedClassNum() {
        return this.completedClassNum;
    }

    public void setCompletedClassNum(int completedClassNum) {
        this.completedClassNum = completedClassNum;
    }

    @Field(
            index = 48,
            type = DataType.WORD,
            desc = "总培训里程"
    )
    public int getTotalKm() {
        return this.totalKm;
    }

    public void setTotalKm(int totalKm) {
        this.totalKm = totalKm;
    }

    @Field(
            index = 50,
            type = DataType.WORD,
            desc = "当前培训部分已完成里程"
    )
    public int getCompletedKm() {
        return this.completedKm;
    }

    public void setCompletedKm(int completedKm) {
        this.completedKm = completedKm;
    }

    @Field(
            index = 52,
            type = DataType.BYTE,
            desc = "是否报读附加消息"
    )
    public int getIsRead() {
        return this.isRead;
    }

    public void setIsRead(int isRead) {
        this.isRead = isRead;
    }

    @Field(
            index = 53,
            type = DataType.BYTE,
            desc = "附加消息长度"
    )
    public int getAddLength() {
        return this.addLength;
    }

    public void setAddLength(int addLength) {
        this.addLength = addLength;
    }

    @Field(
            index = 54,
            type = DataType.STRING,
            desc = "附加消息"
    )
    public String getAddMsg() {
        return this.addMsg;
    }

    public void setAddMsg(String addMsg) {
        this.addMsg = addMsg;
    }
}


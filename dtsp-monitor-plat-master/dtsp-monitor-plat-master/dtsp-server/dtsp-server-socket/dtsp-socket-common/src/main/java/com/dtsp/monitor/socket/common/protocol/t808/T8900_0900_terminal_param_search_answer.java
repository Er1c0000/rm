package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:05
 * @Version 1.0
 */

@Message({"0x0900_0x0503"})
public class T8900_0900_terminal_param_search_answer extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 1283;
    private int msgAttr = 0;
    private int packetNo;
    private int dataLength = 16;
    private String terminalNo;
    private int result;
    private int photoTime;
    private int upSet;
    private int isReadAdd;
    private int classDelayTime;
    private int upTime;
    private int coachDelayTime;
    private int verifyTime;
    private int isCoachAcross;
    private int isStudentAcross;
    private int responseTime;

    public T8900_0900_terminal_param_search_answer() {
    }

    public T8900_0900_terminal_param_search_answer(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_terminal_param_search_answer(int serialNo, String mobileNo) {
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
            type = DataType.BYTE,
            desc = "执行结果"
    )
    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Field(
            index = 28,
            type = DataType.BYTE,
            desc = "定时拍照时间间隔"
    )
    public int getPhotoTime() {
        return this.photoTime;
    }

    public void setPhotoTime(int photoTime) {
        this.photoTime = photoTime;
    }

    @Field(
            index = 29,
            type = DataType.BYTE,
            desc = "照片上传设置"
    )
    public int getUpSet() {
        return this.upSet;
    }

    public void setUpSet(int upSet) {
        this.upSet = upSet;
    }

    @Field(
            index = 30,
            type = DataType.BYTE,
            desc = "是否报读附加消息"
    )
    public int getIsReadAdd() {
        return this.isReadAdd;
    }

    public void setIsReadAdd(int isReadAdd) {
        this.isReadAdd = isReadAdd;
    }

    @Field(
            index = 31,
            type = DataType.BYTE,
            desc = "熄火后停止学时计时的延时时间"
    )
    public int getClassDelayTime() {
        return this.classDelayTime;
    }

    public void setClassDelayTime(int classDelayTime) {
        this.classDelayTime = classDelayTime;
    }

    @Field(
            index = 32,
            type = DataType.WORD,
            desc = "熄火后GNSS数据包上传间隔"
    )
    public int getUpTime() {
        return this.upTime;
    }

    public void setUpTime(int upTime) {
        this.upTime = upTime;
    }

    @Field(
            index = 34,
            type = DataType.WORD,
            desc = "熄火后教练自动登出的延时时间"
    )
    public int getCoachDelayTime() {
        return this.coachDelayTime;
    }

    public void setCoachDelayTime(int coachDelayTime) {
        this.coachDelayTime = coachDelayTime;
    }

    @Field(
            index = 36,
            type = DataType.WORD,
            desc = "重新验证身份时间"
    )
    public int getVerifyTime() {
        return this.verifyTime;
    }

    public void setVerifyTime(int verifyTime) {
        this.verifyTime = verifyTime;
    }

    @Field(
            index = 38,
            type = DataType.BYTE,
            desc = "教练跨校教学"
    )
    public int getIsCoachAcross() {
        return this.isCoachAcross;
    }

    public void setIsCoachAcross(int isCoachAcross) {
        this.isCoachAcross = isCoachAcross;
    }

    @Field(
            index = 39,
            type = DataType.BYTE,
            desc = "学员跨校学习"
    )
    public int getIsStudentAcross() {
        return this.isStudentAcross;
    }

    public void setIsStudentAcross(int isStudentAcross) {
        this.isStudentAcross = isStudentAcross;
    }

    @Field(
            index = 40,
            type = DataType.BYTE,
            desc = "响应平台同类消息时间间隔"
    )
    public int getResponseTime() {
        return this.responseTime;
    }

    public void setResponseTime(int responseTime) {
        this.responseTime = responseTime;
    }
}

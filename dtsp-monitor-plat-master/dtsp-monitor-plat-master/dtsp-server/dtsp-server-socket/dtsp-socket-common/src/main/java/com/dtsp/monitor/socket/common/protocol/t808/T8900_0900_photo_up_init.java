package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:02
 * @Version 1.0
 */

@Message({"0x0900_0x0305"})
public class T8900_0900_photo_up_init extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 773;
    private int msgAttr = 2;
    private int packetNo;
    private int dataLength;
    private String terminalNo;
    private String photoNum;
    private String studentOrCoachNum;
    private int upMode;
    private int channelNo;
    private int photoSize;
    private int eventType;
    private int totalPacket;
    private int photoDataSize;
    private int classId;
    private T0200 t0200;
    private int faceNum;

    public T8900_0900_photo_up_init() {
    }

    public T8900_0900_photo_up_init(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_photo_up_init(int serialNo, String mobileNo) {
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
            length = 10,
            desc = "照片编号"
    )
    public String getPhotoNum() {
        return this.photoNum;
    }

    public void setPhotoNum(String photoNum) {
        this.photoNum = photoNum;
    }

    @Field(
            index = 37,
            type = DataType.BYTES,
            length = 16,
            desc = "学员或教练员编号"
    )
    public String getStudentOrCoachNum() {
        return this.studentOrCoachNum;
    }

    public void setStudentOrCoachNum(String studentOrCoachNum) {
        this.studentOrCoachNum = studentOrCoachNum;
    }

    @Field(
            index = 43,
            type = DataType.BYTE,
            desc = "上传模式"
    )
    public int getUpMode() {
        return this.upMode;
    }

    public void setUpMode(int upMode) {
        this.upMode = upMode;
    }

    @Field(
            index = 44,
            type = DataType.BYTE,
            desc = "摄像头通道号"
    )
    public int getChannelNo() {
        return this.channelNo;
    }

    public void setChannelNo(int channelNo) {
        this.channelNo = channelNo;
    }

    @Field(
            index = 45,
            type = DataType.BYTE,
            desc = "图片尺寸"
    )
    public int getPhotoSize() {
        return this.photoSize;
    }

    public void setPhotoSize(int photoSize) {
        this.photoSize = photoSize;
    }

    @Field(
            index = 46,
            type = DataType.BYTE,
            desc = "发起图片的事件类型"
    )
    public int getEventType() {
        return this.eventType;
    }

    public void setEventType(int eventType) {
        this.eventType = eventType;
    }

    @Field(
            index = 47,
            type = DataType.WORD,
            desc = "总包数"
    )
    public int getTotalPacket() {
        return this.totalPacket;
    }

    public void setTotalPacket(int totalPacket) {
        this.totalPacket = totalPacket;
    }

    @Field(
            index = 49,
            type = DataType.DWORD,
            desc = "照片数据大小"
    )
    public int getPhotoDataSize() {
        return this.photoDataSize;
    }

    public void setPhotoDataSize(int photoDataSize) {
        this.photoDataSize = photoDataSize;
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
            length = 38,
            desc = "GNSS数据包"
    )
    public T0200 getT0200() {
        return this.t0200;
    }

    public void setT0200(T0200 t0200) {
        this.t0200 = t0200;
    }

    @Field(
            index = 95,
            type = DataType.BYTE,
            desc = "人脸识别置信度"
    )
    public int getFaceNum() {
        return this.faceNum;
    }

    public void setFaceNum(int faceNum) {
        this.faceNum = faceNum;
    }
}

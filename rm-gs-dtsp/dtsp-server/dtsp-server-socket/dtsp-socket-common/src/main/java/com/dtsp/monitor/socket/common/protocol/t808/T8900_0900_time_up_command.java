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
 * @Date 2024/6/27 下午11:06
 * @Version 1.0
 */

@Message({"0x8900_0x8205"})
public class T8900_0900_time_up_command extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 33285;
    private int msgAttr = 2;
    private int packetNo;
    private int dataLength;
    private String terminalNo;
    private int searchType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int searchNum;

    public T8900_0900_time_up_command() {
    }

    public T8900_0900_time_up_command(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x8900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_time_up_command(int serialNo, String mobileNo) {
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
            desc = "查询方式"
    )
    public int getSearchType() {
        return this.searchType;
    }

    public void setSearchType(int searchType) {
        this.searchType = searchType;
    }

    @Field(
            index = 28,
            type = DataType.BCD8421,
            length = 6,
            desc = "查询起始时间"
    )
    public LocalDateTime getStartTime() {
        return this.startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    @Field(
            index = 34,
            type = DataType.BCD8421,
            length = 6,
            desc = "查询终止时间"
    )
    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @Field(
            index = 40,
            type = DataType.WORD,
            desc = "查询条数"
    )
    public int getSearchNum() {
        return this.searchNum;
    }

    public void setSearchNum(int searchNum) {
        this.searchNum = searchNum;
    }
}


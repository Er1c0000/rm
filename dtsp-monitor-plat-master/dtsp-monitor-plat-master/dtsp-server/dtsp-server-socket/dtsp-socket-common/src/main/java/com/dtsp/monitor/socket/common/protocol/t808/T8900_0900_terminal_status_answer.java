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

@Message({"0x0900_0x0502"})
public class T8900_0900_terminal_status_answer extends AbstractMessage<Header> {
    private int type = 19;
    private int msgId = 1282;
    private int msgAttr = 0;
    private int packetNo;
    private String terminalNo;
    private int dataLength = 3;
    private int result;
    private int status;
    private int msgLength;
    private String msgContent;

    public T8900_0900_terminal_status_answer() {
    }

    public T8900_0900_terminal_status_answer(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0900".substring(2), 16), serialNo, mobileNo));
    }

    public T8900_0900_terminal_status_answer(int serialNo, String mobileNo) {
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
            desc = "禁训状态"
    )
    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Field(
            index = 29,
            type = DataType.BYTE,
            desc = "提示消息长度"
    )
    public int getMsgLength() {
        return this.msgLength;
    }

    public void setMsgLength(int msgLength) {
        this.msgLength = msgLength;
    }

    @Field(
            index = 30,
            type = DataType.STRING,
            desc = "提示消息内容"
    )
    public String getMsgContent() {
        return this.msgContent;
    }

    public void setMsgContent(String msgContent) {
        this.msgContent = msgContent;

        try {
            this.msgLength = msgContent.getBytes("GBK").length;
            this.dataLength += this.msgLength;
        } catch (Exception var3) {
            this.msgLength = 0;
        }

    }
}

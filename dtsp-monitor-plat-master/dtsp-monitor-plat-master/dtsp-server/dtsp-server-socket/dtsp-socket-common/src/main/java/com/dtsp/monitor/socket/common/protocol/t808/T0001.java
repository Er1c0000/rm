package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:29
 * @Version 1.0
 */

@Message({"0x0001", "0x8001"})
public class T0001 extends AbstractMessage<Header> {
    public static final int Success = 0;
    public static final int Failure = 1;
    public static final int MessageError = 2;
    public static final int NotSupport = 3;
    public static final int AlarmAck = 4;
    private int serialNo;
    private int replyId;
    private int resultCode;

    public T0001() {
    }

    public T0001(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0001".substring(2), 16), serialNo, mobileNo));
    }

    public T0001(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x8001".substring(2), 16), serialNo, mobileNo));
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "应答流水号"
    )
    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    @Field(
            index = 2,
            type = DataType.WORD,
            desc = "应答ID"
    )
    public int getReplyId() {
        return this.replyId;
    }

    public void setReplyId(int replyId) {
        this.replyId = replyId;
    }

    @Field(
            index = 4,
            type = DataType.BYTE,
            desc = "结果（响应码）"
    )
    public int getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }
}

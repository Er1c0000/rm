package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:55
 * @Version 1.0
 */

@Message({"0x8400"})
public class T8400 extends AbstractMessage<Header> {
    public static final int Normal = 0;
    public static final int Listen = 1;
    private int type;
    private String mobileNo;

    public T8400() {
    }

    public T8400(String clientId, int type, String mobileNo) {
        super(new Header(clientId, Integer.parseInt("0x8400".substring(2), 16)));
        this.type = type;
        this.mobileNo = mobileNo;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "标志"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 1,
            type = DataType.STRING,
            length = 20,
            desc = "电话号码"
    )
    public String getMobileNo() {
        return this.mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
}

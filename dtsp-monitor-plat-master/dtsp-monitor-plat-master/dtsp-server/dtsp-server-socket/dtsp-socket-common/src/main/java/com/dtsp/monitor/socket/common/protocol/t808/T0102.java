package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:35
 * @Version 1.0
 */

@Message({"0x0102"})
public class T0102 extends AbstractMessage<Header> {
    private long timeStamp;
    private byte[] token;

    public T0102() {
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "时间戳"
    )
    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    @Field(
            index = 4,
            type = DataType.BYTES,
            length = 256,
            desc = "鉴权密文"
    )
    public byte[] getToken() {
        return this.token;
    }

    public void setToken(byte[] token) {
        this.token = token;
    }
}

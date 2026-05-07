package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:50
 * @Version 1.0
 */

@Message({"0x0901"})
public class T0901 extends AbstractMessage<Header> {
    private int length;
    private byte[] body;

    public T0901() {
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "压缩消息长度"
    )
    public int getLength() {
        return this.length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    @Field(
            index = 4,
            type = DataType.BYTES,
            desc = "压缩消息体"
    )
    public byte[] getBody() {
        return this.body;
    }

    public void setBody(byte[] body) {
        this.body = body;
        this.length = body.length;
    }
}


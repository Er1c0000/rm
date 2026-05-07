package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:41
 * @Version 1.0
 */

@Message({"0x0108"})
public class T0108 extends AbstractMessage<Header> {
    public static final int Terminal = 0;
    public static final int CardReader = 12;
    public static final int Beidou = 52;
    private int type;
    private int result;

    public T0108() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "升级类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 1,
            type = DataType.BYTE,
            desc = "升级结果"
    )
    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }
}

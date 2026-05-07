package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:42
 * @Version 1.0
 */

@Message({"0x0303"})
public class T0303 extends AbstractMessage<Header> {
    private int type;
    private int action;

    public T0303() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "消息类型"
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
            desc = "点播/取消标志 0：取消；1：点播"
    )
    public int getAction() {
        return this.action;
    }

    public void setAction(int action) {
        this.action = action;
    }
}

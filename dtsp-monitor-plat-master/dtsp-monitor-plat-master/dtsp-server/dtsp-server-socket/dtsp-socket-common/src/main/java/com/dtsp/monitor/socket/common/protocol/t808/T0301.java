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

@Message({"0x0301"})
public class T0301 extends AbstractMessage<Header> {
    private int eventId;

    public T0301() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "事件ID"
    )
    public int getEventId() {
        return this.eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }
}

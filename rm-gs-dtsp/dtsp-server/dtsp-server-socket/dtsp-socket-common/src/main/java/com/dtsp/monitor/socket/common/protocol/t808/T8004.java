package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:51
 * @Version 1.0
 */

@Message({"0x8004"})
public class T8004 extends AbstractMessage<Header> {
    private String dateTime;

    public T8004() {
    }

    public T8004(String dateTime) {
        this.dateTime = dateTime;
    }

    @Field(
            index = 0,
            type = DataType.BCD8421,
            length = 6,
            desc = "UTC时间"
    )
    public String getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}


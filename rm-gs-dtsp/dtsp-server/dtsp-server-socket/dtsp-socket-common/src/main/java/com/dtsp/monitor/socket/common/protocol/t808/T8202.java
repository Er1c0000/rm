package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:53
 * @Version 1.0
 */

@Message({"0x8202"})
public class T8202 extends AbstractMessage<Header> {
    private int interval;
    private int validityPeriod;

    public T8202() {
    }

    public T8202(Header header, int interval, int validityPeriod) {
        super(header);
        this.interval = interval;
        this.validityPeriod = validityPeriod;
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "时间间隔（秒）"
    )
    public int getInterval() {
        return this.interval;
    }

    public void setInterval(int interval) {
        this.interval = interval;
    }

    @Field(
            index = 2,
            type = DataType.DWORD,
            desc = "有效期（秒）"
    )
    public int getValidityPeriod() {
        return this.validityPeriod;
    }

    public void setValidityPeriod(int validityPeriod) {
        this.validityPeriod = validityPeriod;
    }
}

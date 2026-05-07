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

@Message({"0x0302"})
public class T0302 extends AbstractMessage<Header> {
    private int serialNo;
    private int answerId;

    public T0302() {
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
            type = DataType.BYTE,
            desc = "答案ID"
    )
    public int getAnswerId() {
        return this.answerId;
    }

    public void setAnswerId(int answerId) {
        this.answerId = answerId;
    }
}

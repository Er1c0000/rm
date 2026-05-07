package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:47
 * @Version 1.0
 */

@Message({"0x0700"})
public class T0700 extends AbstractMessage<Header> {
    private int serialNo;
    private int command;
    private byte[] data;

    public T0700() {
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
            desc = "命令字"
    )
    public int getCommand() {
        return this.command;
    }

    public void setCommand(int command) {
        this.command = command;
    }

    @Field(
            index = 3,
            type = DataType.BYTES,
            desc = "数据块"
    )
    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }
}

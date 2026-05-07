package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:59
 * @Version 1.0
 */

@Message({"0x8805"})
public class T8805 extends AbstractMessage<Header> {
    private int id;
    private int delete;

    public T8805() {
    }

    public T8805(String clientId, int id, int delete) {
        super(new Header(clientId, Integer.parseInt("0x8805".substring(2), 16)));
        this.id = id;
        this.delete = delete;
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "多媒体ID"
    )
    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Field(
            index = 4,
            type = DataType.BYTE,
            desc = "删除标志:0.保留；1.删除；"
    )
    public int getDelete() {
        return this.delete;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }
}

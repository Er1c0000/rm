package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:58
 * @Version 1.0
 */

@Message({"0x8800"})
public class T8800 extends AbstractMessage<Header> {
    private int mediaId;
    private int total;
    private byte[] items;

    public T8800() {
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "多媒体ID"
    )
    public int getMediaId() {
        return this.mediaId;
    }

    public void setMediaId(int mediaId) {
        this.mediaId = mediaId;
    }

    @Field(
            index = 4,
            type = DataType.BYTE,
            desc = "重传包总数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 5,
            type = DataType.BYTES,
            desc = "重传包ID列表"
    )
    public byte[] getItems() {
        return this.items;
    }

    public void setItems(byte[] items) {
        this.items = items;
        this.total = items.length;
    }
}

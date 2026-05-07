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

@Message({"0x0005", "0x8003"})
public class T8003 extends AbstractMessage<Header> {
    private int serialNo;
    private int total;
    private byte[] items;

    public T8003() {
    }

    public T8003(Header header) {
        super(header);
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "原始消息流水号"
    )
    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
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
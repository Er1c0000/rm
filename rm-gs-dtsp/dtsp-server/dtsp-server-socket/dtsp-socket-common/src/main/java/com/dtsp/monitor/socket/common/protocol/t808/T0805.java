package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:50
 * @Version 1.0
 */

@Message({"0x0805"})
public class T0805 extends AbstractMessage<Header> {
    private int serialNo;
    private int result;
    private int total;
    private byte[] items;

    public T0805() {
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
            desc = "结果"
    )
    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Field(
            index = 2,
            type = DataType.WORD,
            desc = "多媒体ID个数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 4,
            type = DataType.BYTES,
            desc = "多媒体ID列表"
    )
    public byte[] getItems() {
        return this.items;
    }

    public void setItems(byte[] items) {
        this.items = items;
        this.total = items.length;
    }
}

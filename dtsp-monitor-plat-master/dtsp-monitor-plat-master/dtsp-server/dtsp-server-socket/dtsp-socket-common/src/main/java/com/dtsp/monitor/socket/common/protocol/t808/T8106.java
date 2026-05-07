package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:52
 * @Version 1.0
 */

@Message({"0x8106"})
public class T8106 extends AbstractMessage<Header> {
    private int total;
    private byte[] id;

    public T8106() {
    }

    public T8106(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x8106".substring(2), 16), serialNo, mobileNo));
    }

    public T8106(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x8106".substring(2), 16), serialNo, mobileNo));
    }

    public T8106(String mobileNo, byte... id) {
        super(new Header(mobileNo, Integer.parseInt("0x8106".substring(2), 16)));
        this.id = id;
        this.total = id.length / 4;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "参数总数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 1,
            type = DataType.BYTES,
            desc = "参数ID列表"
    )
    public byte[] getId() {
        return this.id;
    }

    public void setId(byte[] id) {
        this.id = id;
        this.total = id.length / 4;
    }
}

package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:25
 * @Version 1.0
 */
@Message({"0x8A00", "0x0A00"})
public class T0A00_8A00 extends AbstractMessage<Header> {
    private int e;
    private byte[] n;

    public T0A00_8A00() {
    }

    public T0A00_8A00(int e, byte[] n) {
        this.e = e;
        this.n = n;
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "RSA公钥{e,n}中的e"
    )
    public int getE() {
        return this.e;
    }

    public void setE(int e) {
        this.e = e;
    }

    @Field(
            index = 4,
            type = DataType.BYTES,
            length = 128,
            desc = "RSA公钥{e,n}中的n"
    )
    public byte[] getN() {
        return this.n;
    }

    public void setN(byte[] n) {
        this.n = n;
    }
}

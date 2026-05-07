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

@Message({"0x8108"})
public class T8108 extends AbstractMessage<Header> {
    public static final int Terminal = 0;
    public static final int CardReader = 12;
    public static final int Beidou = 52;
    private int type;
    private String makerId;
    private String version;
    private byte[] packet;

    public T8108() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "升级类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 1,
            type = DataType.STRING,
            length = 5,
            desc = "制造商ID,终端制造商编码"
    )
    public String getMakerId() {
        return this.makerId;
    }

    public void setMakerId(String makerId) {
        this.makerId = makerId;
    }

    @Field(
            index = 7,
            type = DataType.STRING,
            lengthSize = 1,
            desc = "版本号"
    )
    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Field(
            index = 11,
            type = DataType.BYTES,
            lengthSize = 4,
            desc = "数据包"
    )
    public byte[] getPacket() {
        return this.packet;
    }

    public void setPacket(byte[] packet) {
        this.packet = packet;
    }
}


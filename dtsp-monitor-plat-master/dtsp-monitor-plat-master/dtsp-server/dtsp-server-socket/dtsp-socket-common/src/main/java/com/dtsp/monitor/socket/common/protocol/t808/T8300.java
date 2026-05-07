package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Fs;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bin;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:53
 * @Version 1.0
 */

@Message({"0x8300"})
public class T8300 extends AbstractMessage<Header> {
    private int sign;
    private int type;
    private String content;

    public T8300() {
    }

    public T8300(String mobileNo) {
        super(new Header(mobileNo, Integer.parseInt("0x8300".substring(2), 16)));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "标志"
    )
    public int getSign() {
        return this.sign;
    }

    public void setSign(int sign) {
        this.sign = sign;
    }

    public void setSign(int... sign) {
        this.sign = Bin.writeInt(sign);
    }

    @Field(
            index = 1,
            type = DataType.BYTE,
            desc = "类型",
            version = {1}
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Fs({@Field(
            index = 1,
            type = DataType.STRING,
            desc = "文本信息",
            version = {0}
    ), @Field(
            index = 2,
            type = DataType.STRING,
            desc = "文本信息",
            version = {1}
    )})
    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
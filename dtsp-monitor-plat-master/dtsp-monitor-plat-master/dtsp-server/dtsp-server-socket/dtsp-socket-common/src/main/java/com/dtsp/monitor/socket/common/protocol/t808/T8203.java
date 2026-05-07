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

@Message({"0x8203"})
public class T8203 extends AbstractMessage<Header> {
    private int serialNo;
    private int type;

    public T8203() {
    }

    public T8203(String mobileNo, int serialNo, int type) {
        super(new Header(mobileNo, Integer.parseInt("0x8203".substring(2), 16)));
        this.serialNo = serialNo;
        this.type = type;
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "消息流水号"
    )
    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    @Field(
            index = 2,
            type = DataType.DWORD,
            desc = "报警类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }
}

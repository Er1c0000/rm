package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bin;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:56
 * @Version 1.0
 */

@Message({"0x8500"})
public class T8500 extends AbstractMessage<Header> {
    private int sign;

    public T8500() {
    }

    public T8500(String mobileNo) {
        super(new Header(mobileNo, Integer.parseInt("0x8500".substring(2), 16)));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "控制标志"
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
}


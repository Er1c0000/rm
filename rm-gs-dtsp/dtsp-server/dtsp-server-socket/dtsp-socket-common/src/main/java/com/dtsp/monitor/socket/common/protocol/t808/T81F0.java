package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:32
 * @Version 1.0
 */

@Message({"0x81f0"})
public class T81F0 extends AbstractMessage<Header> {
    private int result;

    public T81F0() {
    }

    public T81F0(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x81f0".substring(2), 16), serialNo, mobileNo));
    }

    public T81F0(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x81f0".substring(2), 16), serialNo, mobileNo));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "应答结果"
    )
    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }
}

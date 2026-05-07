package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:52
 * @Version 1.0
 */

@Message({"0x8104"})
public class T8104 extends AbstractMessage<Header> {
    public T8104() {
    }

    public T8104(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x8104".substring(2), 16), serialNo, mobileNo));
    }

    public T8104(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x8104".substring(2), 16), serialNo, mobileNo));
    }
}


package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:32
 * @Version 1.0
 */
@Message({"0x0003"})
public class T0003 extends AbstractMessage<Header> {
    public T0003() {
    }
}


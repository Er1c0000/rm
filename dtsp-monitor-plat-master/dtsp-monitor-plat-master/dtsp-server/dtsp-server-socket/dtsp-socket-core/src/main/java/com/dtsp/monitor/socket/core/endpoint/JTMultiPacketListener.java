package com.dtsp.monitor.socket.core.endpoint;

import com.dtsp.monitor.socket.common.framework.codec.MultiPacket;
import com.dtsp.monitor.socket.common.framework.codec.MultiPacketListener;
import com.dtsp.monitor.socket.common.framework.session.MessageManager;
import com.dtsp.monitor.socket.common.protocol.basics.Header;
import com.dtsp.monitor.socket.common.protocol.t808.T8003;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:00
 * @Version 1.0
 */

public class JTMultiPacketListener extends MultiPacketListener {
    @Autowired
    private MessageManager messageManager;

    public JTMultiPacketListener(int timeout) {
        super(timeout);
    }

    public boolean receiveTimeout(MultiPacket multiPacket) {
        int retryCount = multiPacket.getRetryCount();
        if (retryCount > 5) {
            return false;
        } else {
            T8003 request = new T8003(new Header(Integer.parseInt("0x8003".substring(2), 16), multiPacket.getClientId()));
            request.setSerialNo(multiPacket.getSerialNo());
            List<Integer> notArrived = multiPacket.getNotArrived();
            byte[] items = new byte[notArrived.size()];

            for(int i = 0; i < items.length; ++i) {
                items[i] = ((Integer)notArrived.get(i)).byteValue();
            }

            request.setItems(items);
            if (this.messageManager.notify(request)) {
                multiPacket.addRetryCount(1);
                return true;
            } else {
                return false;
            }
        }
    }
}

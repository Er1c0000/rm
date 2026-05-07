package com.dtsp.monitor.socket.common.framework.codec;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:56
 * @Version 1.0
 */
public class MultiPacketListener {
    protected int timeout;

    public MultiPacketListener() {
        this(30);
    }

    public MultiPacketListener(int timeout) {
        this.timeout = timeout;
    }

    public boolean receiveTimeout(MultiPacket multiPacket) {
        return true;
    }
}

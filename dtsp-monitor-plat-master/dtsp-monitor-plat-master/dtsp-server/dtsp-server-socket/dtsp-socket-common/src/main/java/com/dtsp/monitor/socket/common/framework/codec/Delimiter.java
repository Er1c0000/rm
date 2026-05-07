package com.dtsp.monitor.socket.common.framework.codec;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:52
 * @Version 1.0
 */

public class Delimiter {
    protected byte[] value;
    protected boolean strip;

    public Delimiter(byte[] value) {
        this(value, true);
    }

    public Delimiter(byte[] value, boolean strip) {
        this.value = value;
        this.strip = strip;
    }

    public byte[] getValue() {
        return this.value;
    }

    public boolean isStrip() {
        return this.strip;
    }
}
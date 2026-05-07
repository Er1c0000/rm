package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:27
 * @Version 1.0
 */

public class SignalStrength extends Attribute {
    public static final int attributeId = 48;
    private int value;

    public SignalStrength() {
    }

    public SignalStrength(int value) {
        this.value = value;
    }

    public int getAttributeId() {
        return 48;
    }

    public SignalStrength formBytes(byte... bytes) {
        this.value = bytes[0];
        return this;
    }

    public byte[] toBytes() {
        return new byte[]{(byte)this.value};
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}

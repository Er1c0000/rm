package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:27
 * @Version 1.0
 */

public class TirePressure extends Attribute {
    public static final int attributeId = 5;
    private byte[] value;

    public TirePressure() {
    }

    public TirePressure(byte... value) {
        this.value = value;
    }

    public int getAttributeId() {
        return 5;
    }

    public TirePressure formBytes(byte... bytes) {
        this.value = bytes;
        return this;
    }

    public byte[] toBytes() {
        return this.value;
    }

    public byte[] getValue() {
        return this.value;
    }

    public void setValue(byte[] value) {
        this.value = value;
    }
}


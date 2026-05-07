package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:26
 * @Version 1.0
 */

public class Mileage extends Attribute {
    public static final int attributeId = 1;
    private int value;

    public Mileage() {
    }

    public Mileage(int value) {
        this.value = value;
    }

    public int getAttributeId() {
        return 1;
    }

    public Mileage formBytes(byte... bytes) {
        this.value = Bytes.getInt32(bytes, 0);
        return this;
    }

    public byte[] toBytes() {
        return Bytes.setInt32(new byte[4], 0, this.value);
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}


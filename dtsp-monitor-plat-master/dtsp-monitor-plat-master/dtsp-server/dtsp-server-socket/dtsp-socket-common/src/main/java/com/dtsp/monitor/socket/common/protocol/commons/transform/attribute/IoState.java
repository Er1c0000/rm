package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:25
 * @Version 1.0
 */

public class IoState extends Attribute {
    public static final int attributeId = 42;
    private int value;

    public IoState() {
    }

    public IoState(int value) {
        this.value = value;
    }

    public int getAttributeId() {
        return 42;
    }

    public IoState formBytes(byte... bytes) {
        this.value = Bytes.getInt16(bytes, 0);
        return this;
    }

    public byte[] toBytes() {
        return Bytes.setInt16(new byte[2], 0, this.value);
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}

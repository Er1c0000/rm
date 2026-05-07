package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:25
 * @Version 1.0
 */

public class InOutAreaAlarm extends Attribute {
    public static final int attributeId = 18;
    private byte positionType;
    private int areaId;
    private byte direction;

    public InOutAreaAlarm() {
    }

    public InOutAreaAlarm(byte positionType, int areaId, byte direction) {
        this.positionType = positionType;
        this.areaId = areaId;
        this.direction = direction;
    }

    public int getAttributeId() {
        return 18;
    }

    public InOutAreaAlarm formBytes(byte[] bytes) {
        this.positionType = bytes[0];
        this.areaId = Bytes.getInt32(bytes, 1);
        this.direction = bytes[5];
        return this;
    }

    public byte[] toBytes() {
        byte[] bytes = new byte[6];
        bytes[0] = this.positionType;
        Bytes.setInt32(bytes, 1, this.areaId);
        bytes[5] = this.direction;
        return bytes;
    }

    public byte getPositionType() {
        return this.positionType;
    }

    public void setPositionType(byte positionType) {
        this.positionType = positionType;
    }

    public int getAreaId() {
        return this.areaId;
    }

    public void setAreaId(int areaId) {
        this.areaId = areaId;
    }

    public byte getDirection() {
        return this.direction;
    }

    public void setDirection(byte direction) {
        this.direction = direction;
    }
}

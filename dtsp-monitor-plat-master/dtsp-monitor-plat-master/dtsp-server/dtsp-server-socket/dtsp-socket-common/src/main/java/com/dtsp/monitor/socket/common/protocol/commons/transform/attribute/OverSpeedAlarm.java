package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:26
 * @Version 1.0
 */

public class OverSpeedAlarm extends Attribute {
    public static final int attributeId = 17;
    private byte positionType;
    private Integer areaId;

    public OverSpeedAlarm() {
    }

    public OverSpeedAlarm(byte positionType, Integer areaId) {
        this.positionType = positionType;
        this.areaId = areaId;
    }

    public int getAttributeId() {
        return 17;
    }

    public OverSpeedAlarm formBytes(byte[] bytes) {
        this.positionType = bytes[0];
        if (bytes.length >= 5) {
            this.areaId = Bytes.getInt32(bytes, 1);
        }

        return this;
    }

    public byte[] toBytes() {
        if (this.areaId == null) {
            return new byte[]{this.positionType};
        } else {
            byte[] bytes = new byte[5];
            bytes[0] = this.positionType;
            Bytes.setInt32(bytes, 1, this.areaId);
            return bytes;
        }
    }

    public byte getPositionType() {
        return this.positionType;
    }

    public void setPositionType(byte positionType) {
        this.positionType = positionType;
    }

    public Integer getAreaId() {
        return this.areaId;
    }

    public void setAreaId(Integer areaId) {
        this.areaId = areaId;
    }
}

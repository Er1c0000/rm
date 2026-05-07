package com.dtsp.monitor.socket.common.protocol.commons.transform.attribute;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:26
 * @Version 1.0
 */

public class RouteDriveTimeAlarm extends Attribute {
    public static final int attributeId = 19;
    private int routeId;
    private int driveTime;
    private byte result;

    public RouteDriveTimeAlarm() {
    }

    public RouteDriveTimeAlarm(int routeId, int driveTime, byte result) {
        this.routeId = routeId;
        this.driveTime = driveTime;
        this.result = result;
    }

    public int getAttributeId() {
        return 19;
    }

    public RouteDriveTimeAlarm formBytes(byte[] bytes) {
        this.routeId = Bytes.getInt32(bytes, 0);
        this.driveTime = Bytes.getInt16(bytes, 4);
        this.result = bytes[6];
        return this;
    }

    public byte[] toBytes() {
        byte[] bytes = new byte[7];
        Bytes.setInt32(bytes, 0, this.routeId);
        Bytes.setInt16(bytes, 4, this.driveTime);
        bytes[6] = this.result;
        return bytes;
    }

    public int getRouteId() {
        return this.routeId;
    }

    public void setRouteId(int routeId) {
        this.routeId = routeId;
    }

    public int getDriveTime() {
        return this.driveTime;
    }

    public void setDriveTime(int driveTime) {
        this.driveTime = driveTime;
    }

    public byte getResult() {
        return this.result;
    }

    public void setResult(byte result) {
        this.result = result;
    }
}
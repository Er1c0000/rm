package com.dtsp.monitor.socket.common.framework.codec;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:55
 * @Version 1.0
 */

public class MultiPacket {
    private final int messageId;
    private final String clientId;
    private int serialNo = -1;
    private int retryCount;
    private final int createTime;
    private int activeTime;
    private int count = 0;
    private final byte[][] packets;

    public MultiPacket(int messageId, String clientId, int total) {
        this.messageId = messageId;
        this.clientId = clientId;
        this.createTime = (int)(System.currentTimeMillis() / 1000L);
        this.activeTime = this.createTime;
        this.packets = new byte[total][];
    }

    public byte[][] addAndGet(int packetNo, byte[] packetData) {
        this.activeTime = (int)(System.currentTimeMillis() / 1000L);
        --packetNo;
        if (this.packets[packetNo] == null) {
            this.packets[packetNo] = packetData;
            ++this.count;
        }

        return this.isComplete() ? this.packets : (byte[][])null;
    }

    public List<Integer> getNotArrived() {
        if (this.isComplete()) {
            return null;
        } else {
            int total = this.packets.length;
            List<Integer> result = new ArrayList(total - this.count);

            for(int i = 0; i < total; ++i) {
                if (this.packets[i] == null) {
                    result.add(i + 1);
                }
            }

            return result;
        }
    }

    public void addRetryCount(int retryCount) {
        this.retryCount += retryCount;
        this.activeTime = (int)(System.currentTimeMillis() / 1000L);
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public int getWaitTime() {
        return (int)(System.currentTimeMillis() / 1000L) - this.activeTime;
    }

    public int getTotalWaitTime() {
        return (int)(System.currentTimeMillis() / 1000L) - this.createTime;
    }

    public boolean isComplete() {
        return this.count == this.packets.length;
    }

    public String getClientId() {
        return this.clientId;
    }

    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        if (serialNo == -1) {
            this.serialNo = serialNo;
        }

    }

    public String toString() {
        int length = this.packets.length;
        StringBuilder sb = new StringBuilder(82 + length * 3);
        sb.append('[');
        sb.append("clientId=").append(this.clientId);
        sb.append(", messageId=").append(Integer.toHexString(this.messageId));
        sb.append(", total=").append(length);
        sb.append(", count=").append(this.count);
        sb.append(", retryCount=").append(this.retryCount);
        sb.append(", time=").append(this.getTotalWaitTime());
        sb.append(", packets=");
        sb.append('{');

        for(int i = 0; i < length; ++i) {
            if (this.packets[i] != null) {
                sb.append(i + 1);
            } else {
                sb.append(' ');
            }

            sb.append(',');
        }

        sb.setCharAt(sb.length() - 1, '}');
        sb.append(']');
        return sb.toString();
    }
}
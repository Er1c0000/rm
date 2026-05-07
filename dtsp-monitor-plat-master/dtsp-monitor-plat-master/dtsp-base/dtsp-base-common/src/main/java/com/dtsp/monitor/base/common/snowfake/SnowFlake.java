package com.dtsp.monitor.base.common.snowfake;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SnowFlake {
    private static final Logger LOGGER = LoggerFactory.getLogger(SnowFlake.class);
    private static final long twepoch = 1514736000000L;
    private static final long workerIdBits = 8L;
    private static final long datacenterIdBits = 2L;
    private static final long maxWorkerId = 255L;
    private static final long maxDatacenterId = 3L;
    private static final long sequenceBits = 12L;
    private static final long workerIdShift = 12L;
    private static final long datacenterIdShift = 20L;
    private static final long timestampLeftShift = 22L;
    private static final long sequenceMask = 4095L;
    private long workerId;
    private long datacenterId;
    private long sequence = 0L;
    private long startSeq = 0L;
    private long lastTimestamp = -1L;

    public SnowFlake(long workerId, long datacenterId) {
        if (workerId <= 255L && workerId >= 0L) {
            if (datacenterId <= 3L && datacenterId >= 0L) {
                this.workerId = workerId;
                this.datacenterId = datacenterId;
            } else {
                throw new IllegalArgumentException(String.format("datacenter Id cannot be greater than %d or less than 0", 3L));
            }
        } else {
            throw new IllegalArgumentException(String.format("work id cannot be greater than %d or less than 0", 255L));
        }
    }

    public synchronized long nextId() {
        long timestamp = this.timeGen();
        if (timestamp < this.lastTimestamp) {
            LOGGER.warn("时钟回退{}ms，可能生成重复ID", this.lastTimestamp - timestamp);
        }

        this.sequence = this.sequence + 1L & 4095L;
        if (this.lastTimestamp == timestamp) {
            if (this.sequence == this.startSeq) {
                timestamp = this.tilNextMillis(this.lastTimestamp);
            }
        } else {
            this.startSeq = this.sequence;
        }

        this.lastTimestamp = timestamp;
        return timestamp - 1514736000000L << 22 | this.datacenterId << 20 | this.workerId << 12 | this.sequence;
    }

    public long tilNextMillis(long lastTimestamp) {
        long timestamp;
        for(timestamp = this.timeGen(); timestamp <= lastTimestamp; timestamp = this.timeGen()) {
        }

        return timestamp;
    }

    protected long timeGen() {
        return System.currentTimeMillis();
    }
}

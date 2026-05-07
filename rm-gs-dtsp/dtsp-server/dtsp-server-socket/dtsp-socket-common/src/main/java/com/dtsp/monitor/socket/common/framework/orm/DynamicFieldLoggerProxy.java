package com.dtsp.monitor.socket.common.framework.orm;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import org.apache.commons.lang3.ArrayUtils;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:05
 * @Version 1.0
 */

public class DynamicFieldLoggerProxy extends DynamicField {
    private DynamicField target;

    public DynamicFieldLoggerProxy(DynamicField target) {
        super(target.field, target.property);
        this.target = target;
    }

    public Object readValue(ByteBuf buf, int length) {
        int before = buf.readerIndex();
        Object value = this.target.readValue(buf, length);
        int after = buf.readerIndex();
        String hex = ByteBufUtil.hexDump(buf.slice(before, after - before));
        System.out.println(this.index + "\t[" + hex + "] " + this.desc + ": " + (value.getClass().isArray() ? ArrayUtils.toString(value) : value));
        return value;
    }

    public void writeValue(ByteBuf buf, Object value) {
        int before = buf.writerIndex();
        this.target.writeValue(buf, value);
        int after = buf.writerIndex();
        String hex = ByteBufUtil.hexDump(buf, before, after - before);
        System.out.println(this.index + "\t[" + hex + "] " + this.desc + ": " + value);
    }

    public int compareTo(BasicField that) {
        return this.target.compareTo(that);
    }
}


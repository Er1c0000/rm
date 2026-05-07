package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.DynamicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;
import java.nio.ByteBuffer;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:07
 * @Version 1.0
 */

public class DynamicFieldByteBuffer extends DynamicField<ByteBuffer> {
    public DynamicFieldByteBuffer(Field field, PropertyDescriptor property) {
        super(field, property);
    }

    public ByteBuffer readValue(ByteBuf buf, int length) {
        ByteBuffer byteBuffer = buf.nioBuffer(buf.readerIndex(), length);
        buf.skipBytes(length);
        return byteBuffer;
    }

    public void writeValue(ByteBuf buf, ByteBuffer byteBuffer) {
        if (this.length > 0) {
            byteBuffer.position(byteBuffer.limit() - this.length);
        }

        buf.writeBytes(byteBuffer);
    }
}
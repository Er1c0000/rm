package com.dtsp.monitor.socket.common.framework.orm;

import com.dtsp.monitor.socket.common.annotation.Field;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:05
 * @Version 1.0
 */

public abstract class DynamicField<T> extends BasicField<T> {
    protected static final byte[][] BLOCKS = new byte[][]{new byte[0], new byte[1], new byte[2], new byte[3], new byte[4]};
    protected final int lengthSize;

    public DynamicField(Field field, PropertyDescriptor property) {
        super(field, property);
        this.lengthSize = field.lengthSize();
    }

    public boolean readTo(ByteBuf buf, Object target) throws Exception {
        int length = this.readLength(buf);
        if (!buf.isReadable(length)) {
            return false;
        } else {
            Object value = this.readValue(buf, length);
            this.writeMethod.invoke(target, value);
            return true;
        }
    }

    public void writeTo(Object source, ByteBuf buf) throws Exception {
        Object value = this.readMethod.invoke(source);
        if (value != null) {
            int begin = buf.writerIndex();
            buf.writeBytes(BLOCKS[this.lengthSize]);
            this.writeValue(buf, (T) value);
            int length = buf.writerIndex() - begin - this.lengthSize;
            this.setLength(buf, begin, length);
        }

    }

    protected int readLength(ByteBuf buf) {
        int length;
        switch (this.lengthSize) {
            case 1:
                length = buf.readUnsignedByte();
                break;
            case 2:
                length = buf.readUnsignedShort();
                break;
            case 3:
                length = buf.readUnsignedMedium();
                break;
            case 4:
                length = buf.readInt();
                break;
            default:
                throw new RuntimeException("unsupported lengthSize: " + this.lengthSize + " (expected: 1, 2, 3, 4)");
        }

        return length;
    }

    protected void setLength(ByteBuf buf, int offset, int length) {
        switch (this.lengthSize) {
            case 1:
                buf.setByte(offset, length);
                break;
            case 2:
                buf.setShort(offset, length);
                break;
            case 3:
                buf.setMedium(offset, length);
                break;
            case 4:
                buf.setInt(offset, length);
                break;
            default:
                throw new RuntimeException("unsupported lengthSize: " + this.lengthSize + " (expected: 1, 2, 3, 4)");
        }

    }

    public int compareTo(BasicField that) {
        int r = Integer.compare(this.index, that.index);
        if (r == 0 && BasicField.class.isAssignableFrom(that.getClass())) {
            r = -1;
        }

        return r;
    }
}
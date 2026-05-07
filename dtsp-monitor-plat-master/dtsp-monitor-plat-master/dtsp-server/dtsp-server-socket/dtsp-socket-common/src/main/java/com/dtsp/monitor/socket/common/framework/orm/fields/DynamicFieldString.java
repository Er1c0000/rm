package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.DynamicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;
import java.nio.charset.Charset;
import java.util.Arrays;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:16
 * @Version 1.0
 */

public class DynamicFieldString extends DynamicField<String> {
    private final byte pad;
    private final Charset charset;

    public DynamicFieldString(Field field, PropertyDescriptor property) {
        super(field, property);
        this.pad = field.pad();
        this.charset = Charset.forName(field.charset());
    }

    public String readValue(ByteBuf buf, int length) {
        int len = length > 0 ? length : buf.readableBytes();
        byte[] bytes = new byte[len];
        buf.readBytes(bytes);

        int st;
        for(st = 0; st < len && bytes[st] == this.pad; ++st) {
        }

        while(st < len && bytes[len - 1] == this.pad) {
            --len;
        }

        return new String(bytes, st, len - st, this.charset);
    }

    public void writeValue(ByteBuf buf, String value) {
        byte[] bytes = value.getBytes(this.charset);
        if (this.length > 0) {
            int srcPos = this.length - bytes.length;
            if (srcPos > 0) {
                byte[] pads = new byte[srcPos];
                if (this.pad != 0) {
                    Arrays.fill(pads, this.pad);
                }

                buf.writeBytes(pads);
                buf.writeBytes(bytes);
            } else if (srcPos < 0) {
                buf.writeBytes(bytes, -srcPos, this.length);
                log.warn("字符长度超出限制: {}长度[{}],数据长度[{}],{}", new Object[]{this.desc, this.length, bytes.length, value});
            } else {
                buf.writeBytes(bytes);
            }
        } else {
            buf.writeBytes(bytes);
        }

    }
}

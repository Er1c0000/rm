package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bcd;
import com.dtsp.monitor.socket.common.framework.orm.BasicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:18
 * @Version 1.0
 */

public class FieldStringBCD extends BasicField<String> {
    private int strLen;

    public FieldStringBCD(Field field, PropertyDescriptor property) {
        super(field, property);
        this.strLen = this.length * 2;
    }

    public String readValue(ByteBuf buf, int length) {
        byte[] bytes = new byte[length];
        buf.readBytes(bytes);
        char[] chars = Bcd.toChars(bytes);
        int i = Bcd.indexOf(chars, '0');
        return i == 0 ? new String(chars) : new String(chars, i, chars.length - i);
    }

    public void writeValue(ByteBuf buf, String value) {
        char[] chars = new char[this.strLen];
        int i = this.strLen - value.length();
        if (i >= 0) {
            value.getChars(0, this.strLen - i, chars, i);

            while(i > 0) {
                --i;
                chars[i] = '0';
            }
        } else {
            value.getChars(-i, this.strLen - i, chars, 0);
            log.warn("字符长度超出限制: {}长度[{}],[{}]", new Object[]{this.desc, this.strLen, value});
        }

        byte[] src = Bcd.from(chars);
        buf.writeBytes(src);
    }
}


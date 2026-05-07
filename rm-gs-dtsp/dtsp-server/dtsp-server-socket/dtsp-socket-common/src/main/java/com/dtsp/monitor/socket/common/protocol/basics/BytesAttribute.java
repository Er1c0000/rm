package com.dtsp.monitor.socket.common.protocol.basics;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:28
 * @Version 1.0
 */

@Message
public class BytesAttribute {
    private Integer id;
    private byte[] value;

    public BytesAttribute() {
    }

    public BytesAttribute(Integer id, byte[] value) {
        this.id = id;
        this.value = value;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "附加信息ID",
            version = {-1, 0, 1}
    )
    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Field(
            index = 2,
            type = DataType.BYTES,
            lengthSize = 1,
            desc = "参数值",
            version = {-1, 0, 1}
    )
    public byte[] getValue() {
        return this.value;
    }

    public void setValue(byte[] value) {
        this.value = value;
    }

    public String toString() {
        return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}


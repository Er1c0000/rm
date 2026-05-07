package com.dtsp.monitor.socket.common.protocol.basics;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.commons.Charsets;
import com.dtsp.monitor.socket.common.protocol.commons.transform.TerminalParameterUtils;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:28
 * @Version 1.0
 */

@Message
public class BytesParameter {
    private Integer id;
    private byte[] value;

    public BytesParameter() {
    }

    public BytesParameter(Integer id, byte[] value) {
        this.id = id;
        this.value = value;
    }

    public BytesParameter(Integer id, int value) {
        this.id = id;
        byte[] bytes = TerminalParameterUtils.toBytes(id, value);
        this.value = bytes;
    }

    public BytesParameter(Integer id, String value) {
        this.id = id;
        this.value = value.getBytes(Charsets.GBK);
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "参数ID",
            version = {-1, 0, 1}
    )
    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Field(
            index = 3,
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

package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:59
 * @Version 1.0
 */

public class T8900_0900 extends AbstractMessage<Header> {
    private int type = 19;
    private T8900_0900_content content;

    public T8900_0900() {
    }

    public T8900_0900(int type, T8900_0900_content content) {
        this.type = type;
        this.content = content;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "透传消息类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 1,
            type = DataType.OBJ,
            length = 74,
            desc = "透传消息内容"
    )
    public T8900_0900_content getContent() {
        return this.content;
    }

    public void setContent(T8900_0900_content content) {
        this.content = content;
    }
}

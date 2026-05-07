package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:54
 * @Version 1.0
 */

@Message({"0x8301"})
public class T8301 extends AbstractMessage<Header> {
    private int type;
    private int total;
    private List<Event> items;

    public T8301() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "设置类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 1,
            type = DataType.BYTE,
            desc = "设置总数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 2,
            type = DataType.LIST,
            desc = "事件项列表"
    )
    public List<Event> getItems() {
        return this.items;
    }

    public void setItems(List<Event> items) {
        this.items = items;
    }

    public void addEvent(int id, String content) {
        if (this.items == null) {
            this.items = new ArrayList();
        }

        this.items.add(new Event(id, content));
        this.total = this.items.size();
    }

    public static class Event {
        private int id;
        private String content;

        public Event() {
        }

        public Event(int id, String content) {
            this.id = id;
            this.content = content;
        }

        @Field(
                index = 0,
                type = DataType.BYTE,
                desc = "事件ID"
        )
        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }

        @Field(
                index = 2,
                type = DataType.STRING,
                lengthSize = 1,
                desc = "内容"
        )
        public String getContent() {
            return this.content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}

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
 * @Date 2024/6/27 下午10:55
 * @Version 1.0
 */

@Message({"0x8303"})
public class T8303 extends AbstractMessage<Header> {
    private int type;
    private int total;
    private List<Item> items;

    public T8303() {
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
    public List<Item> getItems() {
        return this.items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public void addItem(int id, String content) {
        if (this.items == null) {
            this.items = new ArrayList();
        }

        this.items.add(new Item(id, content));
        this.total = this.items.size();
    }

    public static class Item {
        private int id;
        private String content;

        public Item() {
        }

        public Item(int id, String content) {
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
                index = 3,
                type = DataType.STRING,
                lengthSize = 2,
                desc = "信息名称"
        )
        public String getContent() {
            return this.content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}

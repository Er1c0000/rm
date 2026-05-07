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
 * @Date 2024/6/27 下午10:57
 * @Version 1.0
 */

@Message({"0x8608"})
public class T8608 extends AbstractMessage<Header> {
    private int type;
    private int total;
    private List<Item> items;

    public T8608() {
    }

    public T8608(String mobileNo) {
        super(new Header(mobileNo, Integer.parseInt("0x8608".substring(2), 16)));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "查询类型"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "区域总数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 1,
            type = DataType.LIST,
            desc = "区域列表"
    )
    public List<Item> getItems() {
        return this.items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
        this.total = items.size();
    }

    public void addItem(int id) {
        if (this.items == null) {
            this.items = new ArrayList();
        }

        this.items.add(new Item(id));
        this.total = this.items.size();
    }

    public static class Item {
        private int id;

        public Item() {
        }

        public Item(int id) {
            this.id = id;
        }

        @Field(
                index = 0,
                type = DataType.DWORD,
                desc = "区域ID"
        )
        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }
}

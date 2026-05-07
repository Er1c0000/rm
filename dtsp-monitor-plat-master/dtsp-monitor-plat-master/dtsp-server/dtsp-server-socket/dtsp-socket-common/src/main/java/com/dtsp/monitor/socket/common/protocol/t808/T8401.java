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

@Message({"0x8401"})
public class T8401 extends AbstractMessage<Header> {
    private int type;
    private int total;
    private List<Item> items;

    public T8401() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "类型"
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
            desc = "总数"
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
            desc = "联系人列表"
    )
    public List<Item> getItems() {
        return this.items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public void add(Item item) {
        if (this.items == null) {
            this.items = new ArrayList();
        }

        this.items.add(item);
        this.total = this.items.size();
    }

    public static class Item {
        private int sign;
        private String phone;
        private String name;

        public Item() {
        }

        public Item(int sign, String phone, String name) {
            this.sign = sign;
            this.phone = phone;
            this.name = name;
        }

        @Field(
                index = 0,
                type = DataType.BYTE,
                desc = "标志"
        )
        public int getSign() {
            return this.sign;
        }

        public void setSign(int sign) {
            this.sign = sign;
        }

        @Field(
                index = 2,
                type = DataType.STRING,
                lengthSize = 1,
                desc = "电话号码"
        )
        public String getPhone() {
            return this.phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        @Field(
                index = 3,
                type = DataType.STRING,
                lengthSize = 1,
                desc = "联系人"
        )
        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

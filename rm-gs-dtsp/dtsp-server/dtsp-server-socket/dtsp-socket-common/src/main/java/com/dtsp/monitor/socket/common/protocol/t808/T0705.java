package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:48
 * @Version 1.0
 */

@Message({"0x0705"})
public class T0705 extends AbstractMessage<Header> {
    private int total;
    private String dateTime;
    private List<Item> items;

    public T0705() {
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "数据项个数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 2,
            type = DataType.BCD8421,
            length = 5,
            desc = "CAN 总线数据接收时间"
    )
    public String getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    @Field(
            index = 7,
            type = DataType.LIST,
            desc = "CAN 总线数据项"
    )
    public List<Item> getItems() {
        return this.items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
        this.total = items.size();
    }

    public static class Item {
        private byte[] id;
        private byte[] data;

        public Item() {
        }

        public Item(byte[] id, byte[] data) {
            this.id = id;
            this.data = data;
        }

        @Field(
                index = 0,
                type = DataType.BYTES,
                length = 4,
                desc = "CAN ID"
        )
        public byte[] getId() {
            return this.id;
        }

        public void setId(byte[] id) {
            this.id = id;
        }

        @Field(
                index = 4,
                type = DataType.BYTES,
                length = 8,
                desc = "CAN DATA"
        )
        public byte[] getData() {
            return this.data;
        }

        public void setData(byte[] data) {
            this.data = data;
        }
    }
}

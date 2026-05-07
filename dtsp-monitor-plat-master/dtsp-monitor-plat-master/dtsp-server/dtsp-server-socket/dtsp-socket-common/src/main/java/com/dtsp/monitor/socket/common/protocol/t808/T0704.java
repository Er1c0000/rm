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
 * @Date 2024/6/27 下午10:47
 * @Version 1.0
 */

@Message({"0x0704"})
public class T0704 extends AbstractMessage<Header> {
    private int total;
    private int type;
    private List<Item> items;

    public T0704() {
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
            type = DataType.BYTE,
            desc = "位置数据类型 0：正常位置批量汇报，1：盲区补报"
    )
    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Field(
            index = 3,
            type = DataType.LIST,
            desc = "位置汇报数据项"
    )
    public List<Item> getItems() {
        return this.items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
        this.total = items.size();
    }

    public static class Item {
        private T0200 position;

        public Item() {
        }

        public Item(T0200 position) {
            this.position = position;
        }

        @Field(
                index = 2,
                type = DataType.OBJ,
                lengthSize = 2,
                desc = "位置汇报数据体"
        )
        public T0200 getPosition() {
            return this.position;
        }

        public void setPosition(T0200 position) {
            this.position = position;
        }
    }
}

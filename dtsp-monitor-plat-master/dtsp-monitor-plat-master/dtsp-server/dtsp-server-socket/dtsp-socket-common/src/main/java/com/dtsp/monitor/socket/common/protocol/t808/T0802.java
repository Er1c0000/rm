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

@Message({"0x0802"})
public class T0802 extends AbstractMessage<Header> {
    private int serialNo;
    private int total;
    private List<Item> items;

    public T0802() {
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "应答流水号"
    )
    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    @Field(
            index = 2,
            type = DataType.WORD,
            desc = "多媒体数据总项数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 4,
            type = DataType.LIST,
            desc = "检索项"
    )
    public List<Item> getItems() {
        return this.items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
        this.total = items.size();
    }

    public static class Item {
        private int id;
        private int type;
        private int channelId;
        private int event;
        private T0200 position;

        public Item() {
        }

        public Item(int id, int type, int channelId, int event, T0200 position) {
            this.id = id;
            this.type = type;
            this.channelId = channelId;
            this.event = event;
            this.position = position;
        }

        @Field(
                index = 0,
                type = DataType.DWORD,
                desc = "多媒体数据ID"
        )
        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }

        @Field(
                index = 4,
                type = DataType.BYTE,
                desc = "多媒体类型 0：图像；1：音频；2：视频"
        )
        public int getType() {
            return this.type;
        }

        public void setType(int type) {
            this.type = type;
        }

        @Field(
                index = 5,
                type = DataType.BYTE,
                desc = "通道ID"
        )
        public int getChannelId() {
            return this.channelId;
        }

        public void setChannelId(int channelId) {
            this.channelId = channelId;
        }

        @Field(
                index = 6,
                type = DataType.BYTE,
                desc = "事件项编码"
        )
        public int getEvent() {
            return this.event;
        }

        public void setEvent(int event) {
            this.event = event;
        }

        @Field(
                index = 7,
                type = DataType.OBJ,
                length = 28,
                desc = "位置信息"
        )
        public T0200 getPosition() {
            return this.position;
        }

        public void setPosition(T0200 position) {
            this.position = position;
        }
    }
}

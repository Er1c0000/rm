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
 * @Date 2024/6/27 下午10:56
 * @Version 1.0
 */

@Message({"0x8602"})
public class T8602 extends AbstractMessage<Header> {
    private int action;
    private int total;
    private List<Item> items;

    public T8602() {
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "设置属性"
    )
    public int getAction() {
        return this.action;
    }

    public void setAction(int action) {
        this.action = action;
    }

    @Field(
            index = 1,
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
            index = 2,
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

    public static class Item {
        private int id;
        private int attribute;
        private int latitudeUL;
        private int longitudeUL;
        private int latitudeLR;
        private int longitudeLR;
        private String startTime;
        private String endTime;
        private int maxSpeed;
        private int duration;

        public Item() {
        }

        public Item(int id, int attribute, int latitudeUL, int longitudeUL, int latitudeLR, int longitudeLR, String startTime, String endTime, int maxSpeed, int duration) {
            this.id = id;
            this.attribute = attribute;
            this.latitudeUL = latitudeUL;
            this.longitudeUL = longitudeUL;
            this.latitudeLR = latitudeLR;
            this.longitudeLR = longitudeLR;
            this.startTime = startTime;
            this.endTime = endTime;
            this.maxSpeed = maxSpeed;
            this.duration = duration;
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

        @Field(
                index = 4,
                type = DataType.WORD,
                desc = "区域属性"
        )
        public int getAttribute() {
            return this.attribute;
        }

        public void setAttribute(int attribute) {
            this.attribute = attribute;
        }

        @Field(
                index = 6,
                type = DataType.DWORD,
                desc = "左上点纬度"
        )
        public int getLatitudeUL() {
            return this.latitudeUL;
        }

        public void setLatitudeUL(int latitudeUL) {
            this.latitudeUL = latitudeUL;
        }

        @Field(
                index = 10,
                type = DataType.DWORD,
                desc = "左上点经度"
        )
        public int getLongitudeUL() {
            return this.longitudeUL;
        }

        public void setLongitudeUL(int longitudeUL) {
            this.longitudeUL = longitudeUL;
        }

        @Field(
                index = 14,
                type = DataType.DWORD,
                desc = "右下点纬度"
        )
        public int getLatitudeLR() {
            return this.latitudeLR;
        }

        public void setLatitudeLR(int latitudeLR) {
            this.latitudeLR = latitudeLR;
        }

        @Field(
                index = 18,
                type = DataType.DWORD,
                desc = "右下点经度"
        )
        public int getLongitudeLR() {
            return this.longitudeLR;
        }

        public void setLongitudeLR(int longitudeLR) {
            this.longitudeLR = longitudeLR;
        }

        @Field(
                index = 22,
                type = DataType.BCD8421,
                length = 6,
                desc = "起始时间"
        )
        public String getStartTime() {
            return this.startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        @Field(
                index = 28,
                type = DataType.BCD8421,
                length = 6,
                desc = "结束时间"
        )
        public String getEndTime() {
            return this.endTime;
        }

        public void setEndTime(String endTime) {
            this.endTime = endTime;
        }

        @Field(
                index = 34,
                type = DataType.WORD,
                desc = "最高速度"
        )
        public int getMaxSpeed() {
            return this.maxSpeed;
        }

        public void setMaxSpeed(int maxSpeed) {
            this.maxSpeed = maxSpeed;
        }

        @Field(
                index = 36,
                type = DataType.BYTE,
                desc = "超速持续时间"
        )
        public int getDuration() {
            return this.duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }
    }
}


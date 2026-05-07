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

@Message({"0x8600"})
public class T8600 extends AbstractMessage<Header> {
    private int action;
    private int total;
    private List<Item> items;

    public T8600() {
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
        private int latitude;
        private int longitude;
        private int radius;
        private String startTime;
        private String endTime;
        private int maxSpeed;
        private int duration;
        private int nightMaxSpeed;
        private String name;

        public Item() {
        }

        public Item(int id, int attribute, int latitude, int longitude, int radius, String startTime, String endTime, int maxSpeed, int duration) {
            this.id = id;
            this.attribute = attribute;
            this.latitude = latitude;
            this.longitude = longitude;
            this.radius = radius;
            this.startTime = startTime;
            this.endTime = endTime;
            this.maxSpeed = maxSpeed;
            this.duration = duration;
        }

        public Item(int id, int attribute, int latitude, int longitude, int radius, String startTime, String endTime, int maxSpeed, int duration, int nightMaxSpeed, String name) {
            this.id = id;
            this.attribute = attribute;
            this.latitude = latitude;
            this.longitude = longitude;
            this.radius = radius;
            this.startTime = startTime;
            this.endTime = endTime;
            this.maxSpeed = maxSpeed;
            this.duration = duration;
            this.nightMaxSpeed = nightMaxSpeed;
            this.name = name;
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
                desc = "中心点纬度"
        )
        public int getLatitude() {
            return this.latitude;
        }

        public void setLatitude(int latitude) {
            this.latitude = latitude;
        }

        @Field(
                index = 10,
                type = DataType.DWORD,
                desc = "中心点经度"
        )
        public int getLongitude() {
            return this.longitude;
        }

        public void setLongitude(int longitude) {
            this.longitude = longitude;
        }

        @Field(
                index = 14,
                type = DataType.DWORD,
                desc = "半径(m)"
        )
        public int getRadius() {
            return this.radius;
        }

        public void setRadius(int radius) {
            this.radius = radius;
        }

        @Field(
                index = 18,
                type = DataType.BCD8421,
                length = 6,
                desc = "起始时间（yyMMddHHmmss）"
        )
        public String getStartTime() {
            return this.startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        @Field(
                index = 24,
                type = DataType.BCD8421,
                length = 6,
                desc = "结束时间（yyMMddHHmmss）"
        )
        public String getEndTime() {
            return this.endTime;
        }

        public void setEndTime(String endTime) {
            this.endTime = endTime;
        }

        @Field(
                index = 30,
                type = DataType.WORD,
                desc = "最高速度(km/h)"
        )
        public int getMaxSpeed() {
            return this.maxSpeed;
        }

        public void setMaxSpeed(int maxSpeed) {
            this.maxSpeed = maxSpeed;
        }

        @Field(
                index = 32,
                type = DataType.BYTE,
                desc = "超速持续时间(s)"
        )
        public int getDuration() {
            return this.duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        @Field(
                index = 33,
                type = DataType.WORD,
                desc = "夜间最高速度",
                version = {1}
        )
        public int getNightMaxSpeed() {
            return this.nightMaxSpeed;
        }

        public void setNightMaxSpeed(int nightMaxSpeed) {
            this.nightMaxSpeed = nightMaxSpeed;
        }

        @Field(
                index = 37,
                type = DataType.STRING,
                lengthSize = 2,
                desc = "区域名称",
                version = {1}
        )
        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

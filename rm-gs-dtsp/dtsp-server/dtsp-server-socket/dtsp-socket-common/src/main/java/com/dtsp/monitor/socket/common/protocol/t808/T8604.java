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

@Message({"0x8604"})
public class T8604 extends AbstractMessage<Header> {
    private int id;
    private int attribute;
    private String startTime;
    private String endTime;
    private int maxSpeed;
    private int duration;
    private int total;
    private List<Coordinate> items;

    public T8604() {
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
            type = DataType.BCD8421,
            length = 6,
            desc = "起始时间(yyMMddHHmmss)"
    )
    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    @Field(
            index = 12,
            type = DataType.BCD8421,
            length = 6,
            desc = "结束时间(yyMMddHHmmss)"
    )
    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    @Field(
            index = 18,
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
            index = 20,
            type = DataType.BYTE,
            desc = "超速持续时间"
    )
    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Field(
            index = 21,
            type = DataType.WORD,
            desc = "顶点数"
    )
    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 23,
            type = DataType.LIST,
            desc = "顶点列表"
    )
    public List<Coordinate> getItems() {
        return this.items;
    }

    public void setItems(List<Coordinate> items) {
        this.items = items;
        this.total = items.size();
    }

    public void addVertex(int latitude, int longitude) {
        if (this.items == null) {
            this.items = new ArrayList();
        }

        this.items.add(new Coordinate(latitude, longitude));
        this.total = this.items.size();
    }

    public static class Coordinate {
        private int latitude;
        private int longitude;

        public Coordinate() {
        }

        public Coordinate(int latitude, int longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }

        @Field(
                index = 0,
                type = DataType.DWORD,
                desc = "纬度"
        )
        public int getLatitude() {
            return this.latitude;
        }

        public void setLatitude(int latitude) {
            this.latitude = latitude;
        }

        @Field(
                index = 4,
                type = DataType.DWORD,
                desc = "经度"
        )
        public int getLongitude() {
            return this.longitude;
        }

        public void setLongitude(int longitude) {
            this.longitude = longitude;
        }
    }
}

package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:58
 * @Version 1.0
 */

@Message({"0x8803"})
public class T8803 extends AbstractMessage<Header> {
    private int type;
    private int channelId;
    private int event;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int delete;

    public T8803() {
    }

    public T8803(String mobileNo) {
        super(new Header(mobileNo, Integer.parseInt("0x8803".substring(2), 16)));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "多媒体类型:0.图像；1.音频；2.视频；"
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
            desc = "通道ID"
    )
    public int getChannelId() {
        return this.channelId;
    }

    public void setChannelId(int channelId) {
        this.channelId = channelId;
    }

    @Field(
            index = 2,
            type = DataType.BYTE,
            desc = "事件项编码:0.平台下发指令；1.定时动作；2.抢劫报警触发；3.碰撞侧翻报警触发；其他保留"
    )
    public int getEvent() {
        return this.event;
    }

    public void setEvent(int event) {
        this.event = event;
    }

    @Field(
            index = 3,
            type = DataType.BCD8421,
            length = 6,
            desc = "起始时间YY-MM-DD-hh-mm-ss"
    )
    public LocalDateTime getStartTime() {
        return this.startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    @Field(
            index = 9,
            type = DataType.BCD8421,
            length = 6,
            desc = "结束时间YY-MM-DD-hh-mm-ss"
    )
    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @Field(
            index = 15,
            type = DataType.BYTE,
            desc = "删除标志:0.保留；1.删除；"
    )
    public int getDelete() {
        return this.delete;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }
}


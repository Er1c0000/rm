package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:58
 * @Version 1.0
 */

@Message({"0x8801"})
public class T8801 extends AbstractMessage<Header> {
    private int channelId;
    private int command;
    private int time;
    private int save;
    private int resolution;
    private int quality;
    private int brightness;
    private int contrast;
    private int saturation;
    private int chroma;

    public T8801() {
    }

    @Field(
            index = 0,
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
            index = 1,
            type = DataType.WORD,
            desc = "拍摄命令"
    )
    public int getCommand() {
        return this.command;
    }

    public void setCommand(int command) {
        this.command = command;
    }

    @Field(
            index = 3,
            type = DataType.WORD,
            desc = "拍照间隔/录像时间"
    )
    public int getTime() {
        return this.time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    @Field(
            index = 5,
            type = DataType.BYTE,
            desc = "保存标志"
    )
    public int getSave() {
        return this.save;
    }

    public void setSave(int save) {
        this.save = save;
    }

    @Field(
            index = 6,
            type = DataType.BYTE,
            desc = "分辨率"
    )
    public int getResolution() {
        return this.resolution;
    }

    public void setResolution(int resolution) {
        this.resolution = resolution;
    }

    @Field(
            index = 7,
            type = DataType.BYTE,
            desc = "质量"
    )
    public int getQuality() {
        return this.quality;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }

    @Field(
            index = 8,
            type = DataType.BYTE,
            desc = "亮度"
    )
    public int getBrightness() {
        return this.brightness;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }

    @Field(
            index = 9,
            type = DataType.BYTE,
            desc = "对比度"
    )
    public int getContrast() {
        return this.contrast;
    }

    public void setContrast(int contrast) {
        this.contrast = contrast;
    }

    @Field(
            index = 10,
            type = DataType.BYTE,
            desc = "饱和度"
    )
    public int getSaturation() {
        return this.saturation;
    }

    public void setSaturation(int saturation) {
        this.saturation = saturation;
    }

    @Field(
            index = 11,
            type = DataType.BYTE,
            desc = "色度"
    )
    public int getChroma() {
        return this.chroma;
    }

    public void setChroma(int chroma) {
        this.chroma = chroma;
    }
}

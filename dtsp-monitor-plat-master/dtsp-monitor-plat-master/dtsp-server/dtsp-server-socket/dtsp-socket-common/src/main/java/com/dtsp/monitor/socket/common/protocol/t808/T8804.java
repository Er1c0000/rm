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

@Message({"0x8804"})
public class T8804 extends AbstractMessage<Header> {
    private int command;
    private int time;
    private int save;
    private int audioSampleRate;

    public T8804() {
    }

    public T8804(String mobileNo) {
        super(new Header(mobileNo, Integer.parseInt("0x8804".substring(2), 16)));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "录音命令"
    )
    public int getCommand() {
        return this.command;
    }

    public void setCommand(int command) {
        this.command = command;
    }

    @Field(
            index = 1,
            type = DataType.WORD,
            desc = "单位为秒（s），0 表示一直录音"
    )
    public int getTime() {
        return this.time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    @Field(
            index = 3,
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
            index = 4,
            type = DataType.BYTE,
            desc = "音频采样率"
    )
    public int getAudioSampleRate() {
        return this.audioSampleRate;
    }

    public void setAudioSampleRate(int audioSampleRate) {
        this.audioSampleRate = audioSampleRate;
    }
}

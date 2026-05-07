package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:52
 * @Version 1.0
 */

@Message({"0x8105"})
public class T8105 extends AbstractMessage<Header> {
    private int command;
    private String parameter;

    public T8105() {
    }

    public T8105(String mobileNo, int command, String parameter) {
        super(new Header(mobileNo, Integer.parseInt("0x8105".substring(2), 16)));
        this.command = command;
        this.parameter = parameter;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "命令字"
    )
    public int getCommand() {
        return this.command;
    }

    public void setCommand(int command) {
        this.command = command;
    }

    @Field(
            index = 1,
            type = DataType.STRING,
            desc = "命令参数"
    )
    public String getParameter() {
        return this.parameter;
    }

    public void setParameter(String parameter) {
        this.parameter = parameter;
    }
}

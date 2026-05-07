package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:31
 * @Version 1.0
 */

@Message({"0x01f1"})
public class T01F1 extends AbstractMessage<Header> {
    private String platNum;
    private String platSecret;

    public T01F1() {
    }

    public T01F1(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x01f1".substring(2), 16), serialNo, mobileNo));
    }

    public T01F1(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x01f1".substring(2), 16), serialNo, mobileNo));
    }

    @Field(
            index = 0,
            type = DataType.BYTES,
            length = 5,
            desc = "平台编号"
    )
    public String getPlatNum() {
        return this.platNum;
    }

    public void setPlatNum(String platNum) {
        this.platNum = platNum;
    }

    @Field(
            index = 5,
            type = DataType.BYTES,
            length = 8,
            desc = "密码"
    )
    public String getPlatSecret() {
        return this.platSecret;
    }

    public void setPlatSecret(String platSecret) {
        this.platSecret = platSecret;
    }
}


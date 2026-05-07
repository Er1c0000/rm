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
 * @Date 2024/6/27 下午10:54
 * @Version 1.0
 */

@Message({"0x8302"})
public class T8302 extends AbstractMessage<Header> {
    private int sign;
    private String content;
    private List<Option> options;

    public T8302() {
    }

    public void buildSign(int[] signs) {
        int sign = 0;
        int[] var3 = signs;
        int var4 = signs.length;

        for(int var5 = 0; var5 < var4; ++var5) {
            int b = var3[var5];
            sign |= 1 << b;
        }

        this.sign = sign;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "标志"
    )
    public int getSign() {
        return this.sign;
    }

    public void setSign(int sign) {
        this.sign = sign;
    }

    @Field(
            index = 2,
            type = DataType.STRING,
            lengthSize = 1,
            desc = "问题"
    )
    public String getContent() {
        return this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Field(
            index = 2,
            type = DataType.LIST,
            desc = "候选答案列表"
    )
    public List<Option> getOptions() {
        return this.options;
    }

    public void setOptions(List<Option> options) {
        this.options = options;
    }

    public static class Option {
        private int id;
        private String content;

        public Option() {
        }

        public Option(int id, String content) {
            this.id = id;
            this.content = content;
        }

        @Field(
                index = 0,
                type = DataType.BYTE,
                desc = "答案ID"
        )
        public int getId() {
            return this.id;
        }

        public void setId(int id) {
            this.id = id;
        }

        @Field(
                index = 3,
                type = DataType.STRING,
                lengthSize = 2,
                desc = "答案内容"
        )
        public String getContent() {
            return this.content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}

package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.BytesParameter;
import com.dtsp.monitor.socket.common.protocol.basics.Header;
import com.dtsp.monitor.socket.common.protocol.commons.transform.TerminalParameterUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:52
 * @Version 1.0
 */

@Message({"0x8103"})
public class T8103 extends AbstractMessage<Header> {
    private int total;
    private int packetNum;
    private List<BytesParameter> bytesParameters;

    public T8103() {
    }

    public T8103(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x8103".substring(2), 16), serialNo, mobileNo));
    }

    public T8103(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x8103".substring(2), 16), serialNo, mobileNo));
    }

    public T8103(String mobileNo) {
        super(new Header(mobileNo, Integer.parseInt("0x8103".substring(2), 16)));
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "参数总数"
    )
    public int getTotal() {
        return this.bytesParameters != null ? this.bytesParameters.size() : this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 1,
            type = DataType.BYTE,
            desc = "分包参数个数"
    )
    public int getPacketNum() {
        return this.packetNum;
    }

    public void setPacketNum(int packetNum) {
        this.packetNum = packetNum;
    }

    @Field(
            index = 2,
            type = DataType.LIST,
            desc = "参数项列表"
    )
    public List<BytesParameter> getBytesParameters() {
        return this.bytesParameters;
    }

    public void setBytesParameters(List<BytesParameter> bytesParameters) {
        this.bytesParameters = bytesParameters;
    }

    public void addParameter(BytesParameter bytesParameter) {
        if (this.bytesParameters == null) {
            this.bytesParameters = new ArrayList();
        }

        this.bytesParameters.add(bytesParameter);
    }

    public Map<Integer, String> getParameters() {
        return TerminalParameterUtils.transform(this.bytesParameters);
    }

    public void setParameters(Map<Integer, String> parameters) {
        this.bytesParameters = TerminalParameterUtils.transform(parameters);
    }
}

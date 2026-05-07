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
 * @Date 2024/6/27 下午4:35
 * @Version 1.0
 */

@Message({"0x0104"})
public class T0104 extends AbstractMessage<Header> {
    private int serialNo;
    private int total;
    private int packetNum;
    private List<BytesParameter> bytesParameters;

    public T0104() {
    }

    public T0104(String mobileNo, int serialNo) {
        super(new Header(Integer.parseInt("0x0104".substring(2), 16), serialNo, mobileNo));
    }

    public T0104(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x0104".substring(2), 16), serialNo, mobileNo));
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "应答流水号"
    )
    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    @Field(
            index = 2,
            type = DataType.BYTE,
            desc = "应答参数个数"
    )
    public int getTotal() {
        return this.bytesParameters != null ? this.bytesParameters.size() : this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Field(
            index = 3,
            type = DataType.BYTE,
            desc = "应答参数个数"
    )
    public int getPacketNum() {
        return this.packetNum;
    }

    public void setPacketNum(int packetNum) {
        this.packetNum = packetNum;
    }

    @Field(
            index = 4,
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

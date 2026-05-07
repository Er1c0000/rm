package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:51
 * @Version 1.0
 */

@Message({"0x8100"})
public class T8100 extends AbstractMessage<Header> {
    public static final int Success = 0;
    public static final int AlreadyRegisteredVehicle = 1;
    public static final int NotFoundVehicle = 2;
    public static final int AlreadyRegisteredTerminal = 3;
    public static final int NotFoundTerminal = 4;
    private int serialNo;
    private int resultCode;
    private String platNum;
    private String inscode;
    private String devnum;
    private String certSign;
    private String cert;

    public T8100() {
    }

    public T8100(int serialNo, String mobileNo) {
        super(new Header(Integer.parseInt("0x8100".substring(2), 16), serialNo, mobileNo));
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
            desc = "结果"
    )
    public int getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    @Field(
            index = 3,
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
            index = 8,
            type = DataType.BYTES,
            length = 16,
            desc = "培训机构编号"
    )
    public String getInscode() {
        return this.inscode;
    }

    public void setInscode(String inscode) {
        this.inscode = inscode;
    }

    @Field(
            index = 24,
            type = DataType.BYTES,
            length = 16,
            desc = "计时终端编号"
    )
    public String getDevnum() {
        return this.devnum;
    }

    public void setDevnum(String devnum) {
        this.devnum = devnum;
    }

    @Field(
            index = 40,
            type = DataType.BYTES,
            length = 12,
            desc = "证书口令"
    )
    public String getCertSign() {
        return this.certSign;
    }

    public void setCertSign(String certSign) {
        this.certSign = certSign;
    }

    @Field(
            index = 52,
            type = DataType.STRING,
            desc = "终端证书"
    )
    public String getCert() {
        return this.cert;
    }

    public void setCert(String cert) {
        this.cert = cert;
    }
}
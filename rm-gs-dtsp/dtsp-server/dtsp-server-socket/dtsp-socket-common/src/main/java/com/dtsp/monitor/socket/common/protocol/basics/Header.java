package com.dtsp.monitor.socket.common.protocol.basics;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.commons.MessageId;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:28
 * @Version 1.0
 */

public class Header extends AbstractHeader {
    protected int versionNo = 0;
    protected int messageId;
    protected int properties;
    protected String mobileNo;
    protected int serialNo;
    protected int reserved;
    protected Integer packageTotal;
    protected Integer packageNo;
    private static final int BODY_LENGTH = 1023;
    private static final int ENCRYPTION = 7168;
    private static final int SUBPACKAGE = 8192;
    private static final int VERSION = 16384;
    private static final int RESERVED = 32768;

    public Header() {
    }

    public Header(int messageId, String mobileNo) {
        this.messageId = messageId;
        this.mobileNo = mobileNo;
    }

    public Header(int messageId, int serialNo, String mobileNo) {
        this.messageId = messageId;
        this.serialNo = serialNo;
        this.mobileNo = mobileNo;
    }

    public Header(String mobileNo, int messageId) {
        this.messageId = messageId;
        this.mobileNo = mobileNo;
    }

    @Field(
            index = 0,
            type = DataType.BYTE,
            desc = "协议版本号"
    )
    public int getVersionNo() {
        return this.versionNo;
    }

    public void setVersionNo(int versionNo) {
        this.versionNo = versionNo;
    }

    @Field(
            index = 1,
            type = DataType.WORD,
            desc = "消息ID"
    )
    public int getMessageId() {
        return this.messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    @Field(
            index = 3,
            type = DataType.WORD,
            desc = "消息体属性"
    )
    public int getProperties() {
        return this.properties;
    }

    public void setProperties(int properties) {
        this.properties = properties;
    }

    @Field(
            index = 5,
            type = DataType.BCD8421,
            length = 8,
            desc = "终端手机号"
    )
    public String getMobileNo() {
        return this.mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    @Field(
            index = 13,
            type = DataType.WORD,
            desc = "流水号"
    )
    public int getSerialNo() {
        return this.serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    @Field(
            index = 15,
            type = DataType.BYTE,
            desc = "预留"
    )
    public int getReserved() {
        return this.reserved;
    }

    public void setReserved(int reserved) {
        this.reserved = reserved;
    }

    @Field(
            index = 16,
            type = DataType.WORD,
            desc = "消息包总数"
    )
    public Integer getPackageTotal() {
        return this.isSubpackage() ? this.packageTotal : null;
    }

    public void setPackageTotal(Integer packageTotal) {
        this.packageTotal = packageTotal;
    }

    @Field(
            index = 18,
            type = DataType.WORD,
            desc = "包序号"
    )
    public Integer getPackageNo() {
        return this.isSubpackage() ? this.packageNo : null;
    }

    public void setPackageNo(Integer packageNo) {
        this.packageNo = packageNo;
    }

    public int getHeadLength() {
        if (this.isVersion()) {
            return this.isSubpackage() ? 20 : 16;
        } else {
            return this.isSubpackage() ? 20 : 16;
        }
    }

    public int getBodyLength() {
        return this.properties & 1023;
    }

    public void setBodyLength(int bodyLength) {
        this.properties ^= this.properties & 1023;
        this.properties |= bodyLength;
    }

    public int getEncryption() {
        return (this.properties & 7168) >> 10;
    }

    public void setEncryption(int encryption) {
        this.properties ^= this.properties & 7168;
        this.properties |= encryption << 10;
    }

    public boolean isSubpackage() {
        return (this.properties & 8192) == 8192;
    }

    public void setSubpackage(boolean subpackage) {
        if (subpackage) {
            this.properties |= 8192;
        } else {
            this.properties ^= this.properties & 8192;
        }

    }

    public boolean isVersion() {
        return (this.properties & 16384) == 16384;
    }

    public void setVersion(boolean version) {
        if (version) {
            this.properties |= 16384;
        } else {
            this.properties ^= this.properties & 16384;
        }

    }

    public String getClientId() {
        return this.mobileNo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(102);
        sb.append(MessageId.get(this.messageId));
        sb.append('[');
        sb.append("versionNo=").append(this.versionNo);
        sb.append(", messageId=").append(this.messageId);
        sb.append(", properties=").append(this.properties);
        sb.append(", mobileNo=").append(this.mobileNo);
        sb.append(", serialNo=").append(this.serialNo);
        sb.append(", reserved=").append(this.reserved);
        if (this.isSubpackage()) {
            sb.append(", packageTotal=").append(this.packageTotal);
            sb.append(", packageNo=").append(this.packageNo);
        }

        sb.append(']');
        return sb.toString();
    }
}

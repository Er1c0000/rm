package com.dtsp.monitor.socket.common.framework.orm.model;

import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午3:04
 * @Version 1.0
 */
public abstract class AbstractHeader {
    private boolean verified = true;

    public AbstractHeader() {
    }

    public boolean isVerified() {
        return this.verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public abstract int getMessageId();

    public abstract void setMessageId(int messageId);

    public abstract int getVersionNo();

    public abstract String getClientId();

    public abstract int getSerialNo();

    public abstract int getReserved();

    public abstract void setSerialNo(int serialNo);

    public abstract int getHeadLength();

    public abstract int getBodyLength();

    public abstract String getMobileNo();

    public abstract void setBodyLength(int bodyLength);

    public abstract int getEncryption();

    public abstract boolean isSubpackage();

    public abstract void setSubpackage(boolean subpackage);

    public abstract boolean isVersion();

    public abstract Integer getPackageTotal();

    public abstract void setPackageTotal(Integer packageTotal);

    public abstract Integer getPackageNo();

    public abstract void setPackageNo(Integer packageNo);

    public String toString() {
        return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}

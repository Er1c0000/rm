package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Fs;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.Header;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:41
 * @Version 1.0
 */

@Message({"0x0107"})
public class T0107 extends AbstractMessage<Header> {
    private int deviceType;
    private String makerId;
    private String deviceModel;
    private String deviceId;
    private String simNo;
    private String hardwareVersion;
    private String firmwareVersion;
    private int gnssAttribute;
    private int networkAttribute;

    public T0107() {
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "终端类型",
            version = {0, 1}
    )
    public int getDeviceType() {
        return this.deviceType;
    }

    public void setDeviceType(int deviceType) {
        this.deviceType = deviceType;
    }

    @Field(
            index = 2,
            type = DataType.STRING,
            length = 5,
            desc = "制造商ID,终端制造商编码",
            version = {0, 1}
    )
    public String getMakerId() {
        return this.makerId;
    }

    public void setMakerId(String makerId) {
        this.makerId = makerId;
    }

    @Fs({@Field(
            index = 7,
            type = DataType.STRING,
            length = 20,
            desc = "终端型号",
            version = {0}
    ), @Field(
            index = 7,
            type = DataType.STRING,
            length = 30,
            desc = "终端型号",
            version = {1}
    )})
    public String getDeviceModel() {
        return this.deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    @Fs({@Field(
            index = 27,
            type = DataType.STRING,
            length = 7,
            desc = "终端ID",
            version = {0}
    ), @Field(
            index = 37,
            type = DataType.STRING,
            length = 30,
            desc = "终端ID",
            version = {1}
    )})
    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    @Fs({@Field(
            index = 42,
            type = DataType.BCD8421,
            length = 10,
            desc = "终端SIM卡ICCID",
            version = {0}
    ), @Field(
            index = 67,
            type = DataType.BCD8421,
            length = 10,
            desc = "终端SIM卡ICCID",
            version = {1}
    )})
    public String getSimNo() {
        return this.simNo;
    }

    public void setSimNo(String simNo) {
        this.simNo = simNo;
    }

    @Fs({@Field(
            index = 53,
            type = DataType.STRING,
            lengthSize = 1,
            desc = "硬件版本号",
            version = {0}
    ), @Field(
            index = 78,
            type = DataType.STRING,
            lengthSize = 1,
            desc = "硬件版本号",
            version = {1}
    )})
    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public void setHardwareVersion(String hardwareVersion) {
        this.hardwareVersion = hardwareVersion;
    }

    @Fs({@Field(
            index = 54,
            type = DataType.STRING,
            lengthSize = 1,
            desc = "固件版本号",
            version = {0}
    ), @Field(
            index = 79,
            type = DataType.STRING,
            lengthSize = 1,
            desc = "固件版本号",
            version = {1}
    )})
    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    @Fs({@Field(
            index = 54,
            type = DataType.BYTE,
            desc = "GNSS模块属性",
            version = {0}
    ), @Field(
            index = 79,
            type = DataType.BYTE,
            desc = "GNSS模块属性",
            version = {1}
    )})
    public int getGnssAttribute() {
        return this.gnssAttribute;
    }

    public void setGnssAttribute(int gnssAttribute) {
        this.gnssAttribute = gnssAttribute;
    }

    @Fs({@Field(
            index = 55,
            type = DataType.BYTE,
            desc = "通信模块属性",
            version = {0}
    ), @Field(
            index = 80,
            type = DataType.BYTE,
            desc = "通信模块属性",
            version = {1}
    )})
    public int getNetworkAttribute() {
        return this.networkAttribute;
    }

    public void setNetworkAttribute(int networkAttribute) {
        this.networkAttribute = networkAttribute;
    }
}


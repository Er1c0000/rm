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
 * @Date 2024/6/27 下午4:33
 * @Version 1.0
 */

@Message({"0x0100"})
public class T0100 extends AbstractMessage<Header> {
    private int provinceId;
    private int cityId;
    private String venderId;
    private String model;
    private String sn;
    private String imei;
    private int plateColor;
    private String plateNo;

    public T0100() {
    }

    @Field(
            index = 0,
            type = DataType.WORD,
            desc = "省域ID"
    )
    public int getProvinceId() {
        return this.provinceId;
    }

    public void setProvinceId(int provinceId) {
        this.provinceId = provinceId;
    }

    @Field(
            index = 2,
            type = DataType.WORD,
            desc = "市县域ID"
    )
    public int getCityId() {
        return this.cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    @Fs({@Field(
            index = 4,
            type = DataType.BYTES,
            length = 5,
            desc = "制造商ID",
            version = {-1}
    ), @Field(
            index = 4,
            type = DataType.BYTES,
            length = 5,
            desc = "制造商ID",
            version = {0}
    ), @Field(
            index = 4,
            type = DataType.BYTES,
            length = 11,
            desc = "制造商ID",
            version = {1}
    )})
    public String getVenderId() {
        return this.venderId;
    }

    public void setVenderId(String venderId) {
        this.venderId = venderId;
    }

    @Fs({@Field(
            index = 9,
            type = DataType.BYTES,
            length = 8,
            desc = "终端型号",
            version = {-1}
    ), @Field(
            index = 9,
            type = DataType.BYTES,
            length = 20,
            desc = "终端型号",
            version = {0}
    ), @Field(
            index = 15,
            type = DataType.BYTES,
            length = 30,
            desc = "终端型号",
            version = {1}
    )})
    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Fs({@Field(
            index = 17,
            type = DataType.BYTES,
            length = 7,
            desc = "终端ID",
            version = {-1}
    ), @Field(
            index = 29,
            type = DataType.BYTES,
            length = 7,
            desc = "终端ID",
            version = {0}
    ), @Field(
            index = 45,
            type = DataType.BYTES,
            length = 30,
            desc = "终端ID",
            version = {1}
    )})
    public String getSn() {
        return this.sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    @Fs({@Field(
            index = 21,
            type = DataType.BYTES,
            length = 15,
            desc = "设备标识ASCII码",
            version = {-1}
    ), @Field(
            index = 36,
            type = DataType.BYTES,
            length = 15,
            desc = "设备标识ASCII码",
            version = {0}
    ), @Field(
            index = 75,
            type = DataType.BYTES,
            length = 15,
            desc = "设备标识ASCII码",
            version = {1}
    )})
    public String getImei() {
        return this.imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    @Fs({@Field(
            index = 36,
            type = DataType.BYTE,
            desc = "车牌颜色",
            version = {-1}
    ), @Field(
            index = 51,
            type = DataType.BYTE,
            desc = "车牌颜色",
            version = {0}
    ), @Field(
            index = 90,
            type = DataType.BYTE,
            desc = "车牌颜色",
            version = {1}
    )})
    public int getPlateColor() {
        return this.plateColor;
    }

    public void setPlateColor(int licensePlate) {
        this.plateColor = licensePlate;
    }

    @Fs({@Field(
            index = 37,
            type = DataType.STRING,
            desc = "车辆标识",
            version = {-1}
    ), @Field(
            index = 52,
            type = DataType.STRING,
            desc = "车辆标识",
            version = {0}
    ), @Field(
            index = 91,
            type = DataType.STRING,
            desc = "车辆标识",
            version = {1}
    )})
    public String getPlateNo() {
        return this.plateNo;
    }

    public void setPlateNo(String plateNo) {
        this.plateNo = plateNo;
    }
}

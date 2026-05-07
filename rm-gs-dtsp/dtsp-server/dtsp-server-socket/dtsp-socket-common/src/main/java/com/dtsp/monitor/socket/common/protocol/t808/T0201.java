package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.BytesAttribute;
import com.dtsp.monitor.socket.common.protocol.basics.Header;
import com.dtsp.monitor.socket.common.protocol.commons.transform.Attribute;
import com.dtsp.monitor.socket.common.protocol.commons.transform.PositionAttributeUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:42
 * @Version 1.0
 */

@Message({"0x0500"})
public class T0201 extends AbstractMessage<Header> {
    private int warningMark;
    private int status;
    private int latitude;
    private int longitude;
    private int driveSpeed;
    private int starSpeed;
    private int direction;
    private LocalDateTime dateTime;
    private List<BytesAttribute> bytesAttributes;

    public T0201() {
    }

    @Field(
            index = 0,
            type = DataType.DWORD,
            desc = "报警标志"
    )
    public int getWarningMark() {
        return this.warningMark;
    }

    public void setWarningMark(int warningMark) {
        this.warningMark = warningMark;
    }

    @Field(
            index = 4,
            type = DataType.DWORD,
            desc = "状态"
    )
    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Field(
            index = 8,
            type = DataType.DWORD,
            desc = "纬度"
    )
    public int getLatitude() {
        return this.latitude;
    }

    public void setLatitude(int latitude) {
        this.latitude = latitude;
    }

    @Field(
            index = 12,
            type = DataType.DWORD,
            desc = "经度"
    )
    public int getLongitude() {
        return this.longitude;
    }

    public void setLongitude(int longitude) {
        this.longitude = longitude;
    }

    @Field(
            index = 16,
            type = DataType.WORD,
            desc = "行驶记录速度"
    )
    public int getDriveSpeed() {
        return this.driveSpeed;
    }

    public void setDriveSpeed(int driveSpeed) {
        this.driveSpeed = driveSpeed;
    }

    @Field(
            index = 18,
            type = DataType.WORD,
            desc = "卫星定位速度"
    )
    public int getStarSpeed() {
        return this.starSpeed;
    }

    public void setStarSpeed(int starSpeed) {
        this.starSpeed = starSpeed;
    }

    @Field(
            index = 20,
            type = DataType.WORD,
            desc = "方向"
    )
    public int getDirection() {
        return this.direction;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    @Field(
            index = 21,
            type = DataType.BCD8421,
            length = 6,
            desc = "时间"
    )
    public LocalDateTime getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Field(
            index = 27,
            type = DataType.LIST,
            desc = "位置附加信息"
    )
    public List<BytesAttribute> getBytesAttributes() {
        return this.bytesAttributes;
    }

    public void setBytesAttributes(List<BytesAttribute> bytesAttributes) {
        this.bytesAttributes = bytesAttributes;
    }

    public Map<Integer, Attribute> getAttributes() {
        return PositionAttributeUtils.transform(this.bytesAttributes);
    }

    public void setAttributes(Map<Integer, Attribute> attributes) {
        this.bytesAttributes = PositionAttributeUtils.transform(attributes);
    }
}

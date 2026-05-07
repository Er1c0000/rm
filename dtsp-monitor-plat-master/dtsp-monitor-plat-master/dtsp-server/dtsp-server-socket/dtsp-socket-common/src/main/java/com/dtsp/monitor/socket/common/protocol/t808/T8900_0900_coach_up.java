package com.dtsp.monitor.socket.common.protocol.t808;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午11:00
 * @Version 1.0
 */

public class T8900_0900_coach_up {
    private String coachNo;
    private String coachIdentity;
    private String coachType;
    private T0200 t0200;

    public T8900_0900_coach_up() {
    }

    @Field(
            index = 0,
            type = DataType.BYTES,
            length = 16,
            desc = "教练员编号"
    )
    public String getCoachNo() {
        return this.coachNo;
    }

    public void setCoachNo(String coachNo) {
        this.coachNo = coachNo;
    }

    @Field(
            index = 16,
            type = DataType.BYTES,
            length = 18,
            desc = "教练员身份证号"
    )
    public String getCoachIdentity() {
        return this.coachIdentity;
    }

    public void setCoachIdentity(String coachIdentity) {
        this.coachIdentity = coachIdentity;
    }

    @Field(
            index = 34,
            type = DataType.BYTES,
            length = 2,
            desc = "准教车型"
    )
    public String getCoachType() {
        return this.coachType;
    }

    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }

    @Field(
            index = 36,
            type = DataType.OBJ,
            length = 28,
            desc = "基本GNSS数据包"
    )
    public T0200 getT0200() {
        return this.t0200;
    }

    public void setT0200(T0200 t0200) {
        this.t0200 = t0200;
    }
}


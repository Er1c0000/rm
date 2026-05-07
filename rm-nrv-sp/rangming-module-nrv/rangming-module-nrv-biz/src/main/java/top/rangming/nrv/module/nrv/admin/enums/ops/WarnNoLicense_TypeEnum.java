package top.rangming.nrv.module.nrv.admin.enums.ops;

import com.baomidou.mybatisplus.annotation.IEnum;

public enum WarnNoLicense_TypeEnum implements IEnum<Integer> {
    VEHICLE(1, "车辆"),
    PERSON(2, "驾驶员");

    private Integer value;
    private String msg;

    private WarnNoLicense_TypeEnum(Integer value, String msg) {
        this.value = value;
        this.msg = msg;
    }

    public Integer getValue() {
        return this.value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}

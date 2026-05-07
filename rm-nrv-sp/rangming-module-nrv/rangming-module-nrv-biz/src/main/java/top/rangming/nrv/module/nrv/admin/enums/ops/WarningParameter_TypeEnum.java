package top.rangming.nrv.module.nrv.admin.enums.ops;

import com.baomidou.mybatisplus.annotation.IEnum;

public enum WarningParameter_TypeEnum implements IEnum<Integer> {
    OVER_LOGOUT(1, "超比例停运"),
    ABNORMAL_GATHER(2, "异常聚集"),
    NO_LICENSE(3, "无证运营"),
    OUT_SCOPE(4, "超范围运营"),
    AREA_CAPACITY(5, "重点区域运力监控");

    private Integer value;
    private String msg;

    private WarningParameter_TypeEnum(Integer value, String msg) {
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

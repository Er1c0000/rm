package top.rangming.nrv.module.nrv.admin.enums.ops;

import com.baomidou.mybatisplus.annotation.IEnum;

public enum DataLevelType implements IEnum<Integer> {
    FIRST_AREA(1, "平台一级地区"),
    FIRST_COMPANY(2, "平台一级地区企业"),
    SECOND_AREA(3, "平台二级地区"),
    SECOND_COMPANY(4, "平台二级地区企业");

    private Integer value;
    private String msg;

    private DataLevelType(Integer value, String msg) {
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
package top.rangming.nrv.module.nrv.admin.enums.ops;

import com.baomidou.mybatisplus.annotation.IEnum;

public enum MergeAreaType implements IEnum<Integer> {
    NO(0, "否"),
    YES(1, "是");

    private Integer value;
    private String msg;

    private MergeAreaType(Integer value, String msg) {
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
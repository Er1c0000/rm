package top.rangming.nrv.module.nrv.admin.enums.ops;

import com.baomidou.mybatisplus.annotation.IEnum;

public enum Person_State implements IEnum<Integer> {
    REVOKE(2, "吊销"),
    EXPIRED(5, "过期"),
    LOCKING(6, "锁定"),
    DESTROY(7, "注销"),
    COMPLETE(10, "正常"),
    REVIEW(21, "待审核"),
    ROLLBACK(22, "审核回退"),
    FAILED(23, "审核不通过");

    private Integer value;
    private String msg;

    public static Person_State get(Integer value) {
        Person_State[] items = values();
        Person_State[] var2 = items;
        int var3 = items.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            Person_State item = var2[var4];
            if (item.getValue().equals(value)) {
                return item;
            }
        }

        return null;
    }

    public static String getMsgByValue(Integer value) {
        if (value == null) {
            return "";
        } else {
            Person_State[] items = values();
            Person_State[] var2 = items;
            int var3 = items.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                Person_State item = var2[var4];
                if (item.getValue().equals(value)) {
                    return item.getMsg();
                }
            }

            return "";
        }
    }

    public static Integer getValueByMsg(String msg) {
        if (msg == null) {
            return null;
        } else {
            Person_State[] items = values();
            Person_State[] var2 = items;
            int var3 = items.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                Person_State item = var2[var4];
                if (item.getMsg().equals(msg)) {
                    return item.getValue();
                }
            }

            return null;
        }
    }

    public boolean equals(Integer value) {
        return value == null ? false : this.value.equals(value);
    }

    private Person_State(Integer value, String desc) {
        this.value = value;
        this.msg = desc;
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

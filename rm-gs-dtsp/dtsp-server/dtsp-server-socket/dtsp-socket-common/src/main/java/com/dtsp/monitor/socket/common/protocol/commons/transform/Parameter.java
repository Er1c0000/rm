package com.dtsp.monitor.socket.common.protocol.commons.transform;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:43
 * @Version 1.0
 */
public class Parameter {
    private int id;
    private String value;

    public Parameter() {
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

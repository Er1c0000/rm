package com.dtsp.monitor.socket.common.framework.orm.model;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午3:06
 * @Version 1.0
 */
public enum DataType {
    BYTE(1),
    WORD(2),
    DWORD(4),
    BYTES(-1),
    BCD8421(-1),
    STRING(-1),
    OBJ(-1),
    LIST(-1);

    public int length;

    private DataType(int length) {
        this.length = length;
    }
}
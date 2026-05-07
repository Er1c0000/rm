package com.dtsp.monitor.socket.common.framework.commons.transform;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:01
 * @Version 1.0
 */

public class Bin {
    private static final int[] bits = new int[32];

    public Bin() {
    }

    public static boolean get(int n, int i) {
        return (n & bits[i]) == bits[i];
    }

    public static int set(int n, int i, boolean bool) {
        return bool ? n | bits[i] : n ^ n & bits[i];
    }

    public static int writeInt(int... bit) {
        int r = 0;

        for(int i = 0; i < bit.length; ++i) {
            r = bit[i] > 0 ? r | bits[i] : r ^ r & bits[i];
        }

        return r;
    }

    static {
        bits[0] = 1;

        for(int i = 1; i < bits.length; ++i) {
            bits[i] = bits[i - 1] << 1;
        }

    }
}
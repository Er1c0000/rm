package com.dtsp.monitor.socket.common.framework.commons.transform;

import java.util.Iterator;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:01
 * @Version 1.0
 */

public class Bytes {
    public Bytes() {
    }

    public static int getInt16(byte[] memory, int index) {
        return (memory[index] & 255) << 8 | memory[index + 1] & 255;
    }

    public static int getInt32(byte[] bytes, int start) {
        return (bytes[start] & 255) << 24 | (bytes[start + 1] & 255) << 16 | (bytes[start + 2] & 255) << 8 | bytes[start + 3] & 255;
    }

    public static byte[] setInt16(byte[] memory, int index, int value) {
        memory[index] = (byte)(value >>> 8);
        memory[index + 1] = (byte)value;
        return memory;
    }

    public static byte[] setInt32(byte[] memory, int index, int value) {
        memory[index] = (byte)(value >>> 24);
        memory[index + 1] = (byte)(value >>> 16);
        memory[index + 2] = (byte)(value >>> 8);
        memory[index + 3] = (byte)value;
        return memory;
    }

    public static byte[] hexListToByte(List<String> hexArr) {
        byte[] bytes = new byte[hexArr.size() * 4];
        int index = 0;

        for(Iterator var3 = hexArr.iterator(); var3.hasNext(); index += 4) {
            String idString = (String)var3.next();
            int id = Integer.parseInt(idString.replaceAll("^0[x|X]", ""), 16);
            bytes[index] = (byte)(id >> 24 & 255);
            bytes[index + 1] = (byte)(id >> 16 & 255);
            bytes[index + 2] = (byte)(id >> 8 & 255);
            bytes[index + 3] = (byte)(id >> 0 & 255);
        }

        return bytes;
    }

    public static int[] byteToIntArr(byte[] byteArr) {
        int[] valueArr = new int[byteArr.length / 4];
        int j = 0;
        int value = 0;
        byte[] var4 = byteArr;
        int var5 = byteArr.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            byte i = var4[var6];
            if (j % 4 == 0 && j != 0) {
                valueArr[j / 4 - 1] = value;
                j = 0;
                value = 0;
            }

            value += (i & 255) << j * 8;
            ++j;
        }

        if (j > 0) {
            valueArr[byteArr.length / 4 - 1] = value;
        }

        return valueArr;
    }

    public static int byteArrayToInt(byte[] bytes) {
        int value = 0;

        for(int i = 0; i < bytes.length; ++i) {
            int shift = (bytes.length - 1 - i) * 8;
            value += (bytes[i] & 255) << shift;
        }

        return value;
    }
}

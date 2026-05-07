package com.dtsp.monitor.socket.core.utils;

import cn.hutool.core.util.HexUtil;

/**
 * @version v1.0
 * @ClassName: HexUtils
 * @Description: TODO
 * @Author: mlx99
 * @Date: 2022/8/23 13:18
 */

public class HexUtils extends HexUtil {

    /**
     * hex字符串转byte数组
     * @param inHex 待转换的Hex字符串
     * @return  转换后的byte数组结果
     */
    public static byte[] hexToByteArray(String inHex){
        int hexlen = inHex.length();
        byte[] result;
        if (hexlen % 2 == 1){
            //奇数
            hexlen++;
            result = new byte[(hexlen/2)];
            inHex="0"+inHex;
        }else {
            //偶数
            result = new byte[(hexlen/2)];
        }
        int j=0;
        for (int i = 0; i < hexlen; i+=2){
            result[j]=hexToByte(inHex.substring(i,i+2));
            j++;
        }
        return result;
    }


    /**
     * Hex字符串转byte
     * @param inHex 待转换的Hex字符串
     * @return  转换后的byte
     */
    public static byte hexToByte(String inHex) {
        return (byte) Integer.parseInt(inHex, 16);
    }



    public static byte[] decodeHex(Integer code) {
        return decodeHex(toHex(code));
    }


    public static byte[] decodeHex(Long code) {
        return decodeHex(toHex(code));
    }


}

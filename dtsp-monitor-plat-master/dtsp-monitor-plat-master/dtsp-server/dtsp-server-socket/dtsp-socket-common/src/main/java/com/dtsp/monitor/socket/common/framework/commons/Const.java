package com.dtsp.monitor.socket.common.framework.commons;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:57
 * @Version 1.0
 */

public class Const {
    public static String platNum = "01234";
    public static final String photoPath = "F:\\jt808_img/";
    public static final String uploadPhotoUrl = "http://192.168.100.53:8080/xh/trainTimeImgUpload";
    public static final String logoutUrl = "http://192.168.100.53:8080/xh/studentTrainFinish";
    public static final boolean isMsgReplay = false;
    public static final boolean isAuth = false;
    public static final String phone = "17299841738";
    public static final byte[] delimiter = new byte[]{126};
    public static final boolean isHeartBeat = false;

    public Const() {
    }

    public static void setPlatNum(String platNum1) {
        platNum = platNum1;
    }

    public static String getPlatNum() {
        return platNum;
    }
}

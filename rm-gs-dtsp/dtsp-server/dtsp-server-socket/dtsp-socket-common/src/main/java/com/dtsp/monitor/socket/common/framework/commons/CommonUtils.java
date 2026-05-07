package com.dtsp.monitor.socket.common.framework.commons;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description TODO
 * @Author 闵立雄
 * @Date 2024/6/27 下午4:57
 * @Version 1.0
 */


public class CommonUtils {
    private static final Logger log = LoggerFactory.getLogger(CommonUtils.class);

    public CommonUtils() {
    }

    public static boolean isTransparent(int messageId) {
        return messageId == 2304 || messageId == 35072;
    }

    public static String getMarkId(int messageId, ByteBuf bodyBuf) {
        String markId = "0x" + StringUtils.leftPad(Integer.toHexString(messageId), 4, "0");
        if (isTransparent(messageId)) {
            markId = markId + "_0x" + ByteBufUtil.hexDump(bodyBuf).substring(2, 6);
        }

        return markId;
    }

    public static boolean verifySign(String messageId, ByteBuf bodyBuf, String mobile) {
        return true;
    }

    public static ByteBuf getBodyBuf(String messageId, ByteBuf bodyBuf, int index) {
        if (!messageId.startsWith("0x0900_")) {
            return bodyBuf;
        } else {
            bodyBuf.readerIndex(index);
            ByteBuf buf = bodyBuf.slice(index, bodyBuf.readableBytes() - 256);
            bodyBuf.skipBytes(bodyBuf.readableBytes() - 256);
            return buf;
        }
    }

    public static String getHexString(byte[] b) {
        String result = "";

        for(int i = 0; i < b.length; ++i) {
            result = result + Integer.toString((b[i] & 255) + 256, 16).substring(1);
        }

        return result;
    }
}

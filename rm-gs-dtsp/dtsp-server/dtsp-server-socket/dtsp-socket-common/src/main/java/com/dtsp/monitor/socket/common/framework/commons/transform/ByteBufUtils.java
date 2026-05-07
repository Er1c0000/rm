package com.dtsp.monitor.socket.common.framework.commons.transform;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:01
 * @Version 1.0
 */

public class ByteBufUtils {
    public ByteBufUtils() {
    }

    public static byte bcc(ByteBuf byteBuf) {
        byte cs;
        for(cs = byteBuf.readByte(); byteBuf.isReadable(); cs ^= byteBuf.readByte()) {
        }

        byteBuf.resetReaderIndex();
        return cs;
    }

    public static ByteBuf[] wrappedBuffer(byte[]... bytes) {
        ByteBuf[] result = new ByteBuf[bytes.length];

        for(int i = 0; i < bytes.length; ++i) {
            result[i] = Unpooled.wrappedBuffer(bytes[i]);
        }

        return result;
    }

    public static int indexOf(ByteBuf haystack, byte[] needle) {
        for(int i = haystack.readerIndex(); i < haystack.writerIndex(); ++i) {
            int haystackIndex = i;

            int needleIndex;
            for(needleIndex = 0; needleIndex < needle.length && haystack.getByte(haystackIndex) == needle[needleIndex]; ++needleIndex) {
                ++haystackIndex;
                if (haystackIndex == haystack.writerIndex() && needleIndex != needle.length - 1) {
                    return -1;
                }
            }

            if (needleIndex == needle.length) {
                return i - haystack.readerIndex();
            }
        }

        return -1;
    }

    public static boolean startsWith(ByteBuf haystack, byte[] prefix) {
        int i = 0;
        int j = haystack.readerIndex();

        do {
            if (i >= prefix.length) {
                return true;
            }
        } while(prefix[i++] == haystack.getByte(j++));

        return false;
    }
}


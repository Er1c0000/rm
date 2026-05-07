package com.dtsp.monitor.socket.common.protocol.codec;

import com.dtsp.monitor.socket.common.framework.codec.MessageDecoder;
import com.dtsp.monitor.socket.common.framework.commons.transform.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.UnpooledByteBufAllocator;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:30
 * @Version 1.0
 */
@Slf4j
public class JTMessageDecoder extends MessageDecoder {
    public JTMessageDecoder(String basePackage) {
        super(basePackage);
        log.info("JTMessageDecoder....");
    }

    public boolean verify(ByteBuf buf) {
        byte checkCode = buf.getByte(buf.readableBytes() - 1);
        buf = buf.slice(0, buf.readableBytes() - 1);
        byte calculatedCheckCode = ByteBufUtils.bcc(buf);
        return checkCode == calculatedCheckCode;
    }

    public ByteBuf unescape(ByteBuf source) {
        int low = source.readerIndex();
        int high = source.writerIndex();
        int mark = source.indexOf(low, high, (byte)125);
        if (mark == -1) {
            return source;
        } else {
            List<ByteBuf> bufList = new ArrayList(3);

            do {
                int len = mark + 2 - low;
                bufList.add(this.slice(source, low, len));
                low += len;
                mark = source.indexOf(low, high, (byte)125);
            } while(mark > 0);

            bufList.add(source.slice(low, high - low));
            return new CompositeByteBuf(UnpooledByteBufAllocator.DEFAULT, false, bufList.size(), bufList);
        }
    }

    protected ByteBuf slice(ByteBuf byteBuf, int index, int length) {
        byte second = byteBuf.getByte(index + length - 1);
        if (second == 2) {
            byteBuf.setByte(index + length - 2, 126);
        }

        return byteBuf.slice(index, length - 1);
    }
}
package com.dtsp.monitor.socket.common.protocol.codec;

import com.dtsp.monitor.socket.common.framework.codec.MessageEncoder;
import com.dtsp.monitor.socket.common.framework.commons.transform.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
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
public class JTMessageEncoder extends MessageEncoder {
    public JTMessageEncoder(String basePackage) {
        super(basePackage);
        log.info("JTMessageDecoder....");
    }

    public ByteBuf sign(ByteBuf buf) {
        byte checkCode = ByteBufUtils.bcc(buf);
        buf.writeByte(checkCode);
        return buf;
    }

    public ByteBuf escape(ByteBuf source) {
        int low = source.readerIndex();
        int high = source.writerIndex();
        int mark = source.forEachByte(low, high, (value) -> {
            return value != 125 && value != 126;
        });
        if (mark == -1) {
            return source;
        } else {
            List<ByteBuf> bufList = new ArrayList(5);

            ByteBuf[] bufs;
            do {
                int len = mark + 1 - low;
                bufs = this.slice(source, low, len);
                bufList.add(bufs[0]);
                bufList.add(bufs[1]);
                low += len;
                mark = source.forEachByte(low, high - low, (value) -> {
                    return value != 125 && value != 126;
                });
            } while(mark > 0);

            bufList.add(source.slice(low, high - low));
            bufs = (ByteBuf[])bufList.toArray(new ByteBuf[bufList.size()]);
            return Unpooled.wrappedBuffer(bufs);
        }
    }

    protected ByteBuf[] slice(ByteBuf byteBuf, int index, int length) {
        byte first = byteBuf.getByte(index + length - 1);
        ByteBuf[] bufs = new ByteBuf[]{byteBuf.slice(index, length), null};
        if (first == 125) {
            bufs[1] = Unpooled.wrappedBuffer(new byte[]{1});
        } else {
            byteBuf.setByte(index + length - 1, 125);
            bufs[1] = Unpooled.wrappedBuffer(new byte[]{2});
        }

        return bufs;
    }
}

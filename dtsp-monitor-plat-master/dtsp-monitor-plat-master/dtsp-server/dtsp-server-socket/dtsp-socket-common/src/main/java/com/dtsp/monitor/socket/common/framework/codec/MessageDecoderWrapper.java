package com.dtsp.monitor.socket.common.framework.codec;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:55
 * @Version 1.0
 */

public class MessageDecoderWrapper extends ByteToMessageDecoder {
    private static final Logger log = LoggerFactory.getLogger(MessageDecoderWrapper.class.getSimpleName());
    private MessageDecoder decoder;

    public MessageDecoderWrapper(MessageDecoder decoder) {
        log.info("进入：2");
        this.decoder = decoder;
    }

    protected void decode(ChannelHandlerContext ctx, ByteBuf buf, List<Object> out) {
        Channel channel = ctx.channel();
        log.info("进入解码器：{}", channel.id());
        if (log.isInfoEnabled()) {
            String var5;
            if (buf.readableBytes() < 1048) {
                var5 = ByteBufUtil.hexDump(buf);
            } else {
                var5 = ByteBufUtil.hexDump(buf.slice(0, 32)) + "..." + ByteBufUtil.hexDump(buf.slice(buf.readableBytes() - 32, 32));
            }
        }

        Session session = channel.attr(Session.KEY).get();
        AbstractMessage message = this.decoder.decode(buf, session.getProtocolVersion());
        out.add(message);
        buf.skipBytes(buf.readableBytes());
    }
}
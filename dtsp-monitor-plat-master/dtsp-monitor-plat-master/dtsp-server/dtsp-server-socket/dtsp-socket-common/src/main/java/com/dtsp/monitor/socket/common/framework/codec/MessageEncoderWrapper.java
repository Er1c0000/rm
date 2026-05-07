package com.dtsp.monitor.socket.common.framework.codec;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:55
 * @Version 1.0
 */

public class MessageEncoderWrapper extends MessageToByteEncoder<AbstractMessage> {
    private static final Logger log = LoggerFactory.getLogger(MessageEncoderWrapper.class.getSimpleName());
    private MessageEncoder encoder;
    private byte[] delimiter;

    public MessageEncoderWrapper(MessageEncoder encoder, byte[] delimiter) {
        this.encoder = encoder;
        this.delimiter = delimiter;
    }

    protected void encode(ChannelHandlerContext ctx, AbstractMessage msg, ByteBuf out) {
        if (msg.getHeader().isSubpackage()) {
            int length = 1000;
            ByteBuf buf = this.encoder.bodyEncode(msg);
            Integer packageNo = msg.getHeader().getPackageNo();
            Integer packageTotal = msg.getHeader().getPackageTotal();
            ByteBuf packageBuf = buf.slice((packageNo - 1) * length, msg.getHeader().getBodyLength());
            ByteBuf pBuf = this.encoder.packageEncode(packageBuf, msg.getHeader());
            out.writeBytes(this.delimiter).writeBytes(pBuf).writeBytes(this.delimiter);
        } else {
            ByteBuf buf = this.encoder.encode(msg);
            out.writeBytes(this.delimiter).writeBytes(buf).writeBytes(this.delimiter);
        }

    }
}
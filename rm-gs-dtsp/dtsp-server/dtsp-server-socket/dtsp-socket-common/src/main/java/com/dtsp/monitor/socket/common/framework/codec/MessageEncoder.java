package com.dtsp.monitor.socket.common.framework.codec;

import com.dtsp.monitor.socket.common.framework.orm.BeanMetadata;
import com.dtsp.monitor.socket.common.framework.orm.MessageHelper;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.buffer.Unpooled;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:55
 * @Version 1.0
 */

public abstract class MessageEncoder {
    private static final Logger log = LoggerFactory.getLogger(MessageEncoder.class.getSimpleName());

    public MessageEncoder(String basePackage) {
        MessageHelper.initial(basePackage);
    }

    public abstract ByteBuf escape(ByteBuf buf);

    public abstract ByteBuf sign(ByteBuf buf);

    public ByteBuf encode(AbstractMessage message) {
        AbstractHeader header = message.getHeader();
        int version = header.getVersionNo();
        BeanMetadata bodyMetadata = MessageHelper.getBeanMetadata(message.getClass(), version);
        ByteBuf bodyBuf;
        if (bodyMetadata != null) {
            bodyBuf = PooledByteBufAllocator.DEFAULT.heapBuffer(bodyMetadata.getLength(), 5242880);
            bodyMetadata.encode(bodyBuf, message);
        } else {
            bodyBuf = Unpooled.EMPTY_BUFFER;
            log.info("未找到对应的BeanMetadata[{}]", message.getClass());
        }

        int bodyLen = bodyBuf.readableBytes();
        if (bodyLen > 1000) {
            log.info("消息体不能大于1000b,实际" + bodyLen + "b,开启分包");
            return bodyBuf;
        } else {
            return this.getAllBuf(bodyBuf, header);
        }
    }

    public ByteBuf bodyEncode(AbstractMessage message) {
        AbstractHeader header = message.getHeader();
        int version = header.getVersionNo();
        BeanMetadata bodyMetadata = MessageHelper.getBeanMetadata(message.getClass(), version);
        ByteBuf bodyBuf = PooledByteBufAllocator.DEFAULT.heapBuffer(bodyMetadata.getLength(), 5242880);
        bodyMetadata.encode(bodyBuf, message);
        return bodyBuf;
    }

    public ByteBuf packageEncode(ByteBuf bodyBuf, AbstractHeader header) {
        return this.getAllBuf(bodyBuf, header);
    }

    public ByteBuf getAllBuf(ByteBuf bodyBuf, AbstractHeader header) {
        int version = header.getVersionNo();
        int bodyLen = bodyBuf.readableBytes();
        header.setBodyLength(bodyLen);
        BeanMetadata headMetadata = MessageHelper.getBeanMetadata(header.getClass(), version);
        ByteBuf headerBuf = PooledByteBufAllocator.DEFAULT.heapBuffer(headMetadata.getLength(), 5242880);
        headMetadata.encode(headerBuf, header);
        ByteBuf allBuf = Unpooled.wrappedBuffer(new ByteBuf[]{headerBuf, bodyBuf});
        allBuf = this.sign(allBuf);
        allBuf = this.escape(allBuf);
        return allBuf;
    }
}
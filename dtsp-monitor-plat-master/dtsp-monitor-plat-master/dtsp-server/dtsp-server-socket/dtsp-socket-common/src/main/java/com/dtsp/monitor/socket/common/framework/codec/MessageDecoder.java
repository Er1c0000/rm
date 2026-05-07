package com.dtsp.monitor.socket.common.framework.codec;

import com.dtsp.monitor.socket.common.framework.commons.CommonUtils;
import com.dtsp.monitor.socket.common.framework.commons.TcpServerUtils;
import com.dtsp.monitor.socket.common.framework.mvc.HandlerInterceptor;
import com.dtsp.monitor.socket.common.framework.orm.BeanMetadata;
import com.dtsp.monitor.socket.common.framework.orm.MessageHelper;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.orm.model.RawMessage;
import com.dtsp.monitor.socket.common.framework.session.SessionManager;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:53
 * @Version 1.0
 */
public abstract class MessageDecoder {
    private SessionManager sessionManager;
    @Autowired
    private HandlerInterceptor interceptor;
    private static final Logger log = LoggerFactory.getLogger(MessageDecoder.class.getSimpleName());
    private MultiPacketManager multiPacketManager;

    public MessageDecoder(String basePackage) {
        log.info("MessageDecoder......");
        this.multiPacketManager = MultiPacketManager.getInstance();
        MessageHelper.initial(basePackage);
    }

    public MessageDecoder(String basePackage, SessionManager sessionManager) {
        this(basePackage);
        this.sessionManager = sessionManager;
    }

    public abstract ByteBuf unescape(ByteBuf buf);

    public abstract boolean verify(ByteBuf buf);

    public AbstractMessage decode(ByteBuf buf) {
        return this.decode(buf, 0);
    }

    public AbstractMessage decode(ByteBuf buf, int version) {
        byte[] bytes = new byte[buf.readableBytes()];
        buf.readBytes(bytes);
        buf.readerIndex(0);
        buf = this.unescape(buf);
        log.info("收到：{}", ByteBufUtil.hexDump(buf));
        boolean verified = this.verify(buf);
        if (!verified) {
            log.error("校验码错误" + ByteBufUtil.hexDump(buf));
            return this.decodeError();
        } else {
            buf = buf.slice(0, buf.readableBytes() - 1);
            Class<? extends AbstractHeader> headerClass = (Class<? extends AbstractHeader>) MessageHelper.getHeaderClass();
            BeanMetadata<? extends AbstractHeader> headMetadata = MessageHelper.getBeanMetadata(headerClass, version);

            AbstractHeader header;
            try {
                header = (AbstractHeader)headMetadata.decode(buf);
            } catch (Exception var18) {
                log.error(String.format("错误指令：%s,解析失败原因：%s", ByteBufUtil.hexDump(buf), var18.getMessage()));
                return this.decodeError();
            }

            try {
                header.setVerified(verified);
                if (this.sessionManager != null) {
                    Integer v = this.sessionManager.getVersion(header.getClientId());
                    if (v != null) {
                        version = v;
                    }
                }

                int headLen = header.getHeadLength();
                int bodyLen = header.getBodyLength();
                buf.readerIndex(headLen);
                ByteBuf buf1 = buf.slice(0, 10);
                Object message;
                if (header.isSubpackage()) {
                    log.info("有分包");
                    byte[] packet_bytes = new byte[bodyLen];
                    buf.readBytes(packet_bytes);
                    byte[][] packages = this.multiPacketManager.addAndGet(header, packet_bytes);
                    TcpServerUtils.setPacketMsgMap(header, bytes);
                    if (null == packages) {
                        return this.decodeError(header, "包为空");
                    }

                    ByteBuf bodyBuf = Unpooled.wrappedBuffer(packages);
                    String messageId = CommonUtils.getMarkId(header.getMessageId(), bodyBuf);
                    if (!CommonUtils.verifySign(messageId, bodyBuf, header.getMobileNo())) {
                        return this.decodeError(header, "验签失败");
                    }

                    BeanMetadata<? extends AbstractMessage> bodyMetadata = MessageHelper.getBeanMetadata(messageId, version);
                    if (bodyMetadata != null) {
                        message = bodyMetadata.decode(CommonUtils.getBodyBuf(messageId, bodyBuf, 0));
                    } else {
                        message = new RawMessage();
                        log.info("未找到对应的BeanMetadata[{}]", header);
                    }

                    ((AbstractMessage)message).setMarkId(messageId);
                    ((AbstractMessage)message).setHeader(header);
                    TcpServerUtils.transPacketMsgMap((AbstractMessage)message);
                } else {
                    log.info("无分包");
                    String messageId = CommonUtils.getMarkId(header.getMessageId(), buf);
                    if (!CommonUtils.verifySign(messageId, buf, header.getMobileNo())) {
                        return this.decodeError(header, "验签失败");
                    }

                    BeanMetadata<? extends AbstractMessage> bodyMetadata = MessageHelper.getBeanMetadata(messageId, version);
                    log.info("bodyMetaData:{}", bodyMetadata);
                    if (bodyMetadata != null) {
                        message = bodyMetadata.decode(CommonUtils.getBodyBuf(messageId, buf, headLen));
                    } else {
                        message = new RawMessage();
                        log.info("未找到对应的BeanMetadata[{}]", header);
                    }

                    ((AbstractMessage)message).setMarkId(messageId);
                    ((AbstractMessage)message).setHeader(header);
                    TcpServerUtils.setReplayMsgMap((AbstractMessage)message, bytes);
                }

                //log.info("message:{}", message);
                return (AbstractMessage)message;
            } catch (Exception var17) {
                return this.decodeError(header, var17.getMessage());
            }
        }
    }

    public AbstractMessage decodeError(AbstractHeader header, String message) {
        log.info("decodeError:{}", message);
        return this.interceptor.error(header);
    }

    public AbstractMessage decodeError() {
        return this.interceptor.error();
    }
}

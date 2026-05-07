package com.dtsp.monitor.socket.common.framework.netty;

import cn.hutool.core.thread.ThreadUtil;
import com.dtsp.monitor.socket.common.framework.commons.MsgUtils;
import com.dtsp.monitor.socket.common.framework.commons.TcpClientUtils;
import com.dtsp.monitor.socket.common.framework.mvc.HandlerInterceptor;
import com.dtsp.monitor.socket.common.framework.mvc.HandlerMapping;
import com.dtsp.monitor.socket.common.framework.mvc.handler.Handler;
import com.dtsp.monitor.socket.common.framework.orm.BeanMetadata;
import com.dtsp.monitor.socket.common.framework.orm.MessageHelper;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import com.dtsp.monitor.socket.common.framework.session.SessionManager;
import com.dtsp.monitor.socket.common.protocol.t808.T0001;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 上午11:34
 * @Version 1.0
 */
@Sharable
public class TCPServerHandler extends ChannelInboundHandlerAdapter {
    private static final Logger log = LoggerFactory.getLogger(TCPServerHandler.class.getSimpleName());
    private HandlerMapping handlerMapping;
    private HandlerInterceptor interceptor;
    private SessionManager sessionManager;

    public TCPServerHandler(HandlerMapping handlerMapping, HandlerInterceptor interceptor, SessionManager sessionManager) {
        this.handlerMapping = handlerMapping;
        this.interceptor = interceptor;
        this.sessionManager = sessionManager;
    }

    public void channelRead(ChannelHandlerContext ctx, Object msg) {
        log.debug("收到msg:{}", msg);
        if (msg instanceof AbstractMessage) {
            ThreadUtil.execAsync(()->channelHandler(ctx, (AbstractMessage) msg));
        }
    }

    private void channelHandler(ChannelHandlerContext ctx, AbstractMessage request){
        Channel channel = ctx.channel();
        Session session = (Session)channel.attr(Session.KEY).get();
        long time = session.access();

        AbstractMessage response;
        try {
            if (request.getMessageId() == 32769) {
                request.getHeader().setMessageId(((T0001)request).getReplyId());
                response = this.interceptor.error(request, session);
                ctx.writeAndFlush(response);
                return;
            }
            System.out.println(Arrays.binarySearch(new int[]{496, 497}, request.getMessageId()) < 0);
            if (session.isAuth() && Arrays.binarySearch(new int[]{496, 497}, request.getMessageId()) < 0) {
                response = this.interceptor.notSupported(request, session);
                ctx.writeAndFlush(response);
                return;
            }

            Handler handler = this.handlerMapping.getHandler(request.getMarkId());
            if (handler != null) {
                if (!this.interceptor.beforeHandle(request, session)) {
                    return;
                }

                response = handler.invoke(request, session);
                if (handler.returnVoid) {
                    response = this.interceptor.successful(request, session);
                } else {
                    this.interceptor.afterHandle(request, response, session);
                }
            } else {
                response = this.interceptor.notSupported(request, session);
            }
        } catch (Exception var20) {
            Exception e = var20;
            log.warn(String.valueOf(request), e);
            response = this.interceptor.exceptional(request, session, e);
        }

        long nowTime = System.currentTimeMillis();
        time = nowTime - time;
        if (time > 200L) {
            log.info("=========消息ID{},处理耗时{}ms,", Integer.toHexString(request.getMessageId()), time);
        }
        /*
        if (response != null) {
            log.info("response:{}", response);
            int version = response.getHeader().getVersionNo();
            BeanMetadata bodyMetadata = MessageHelper.getBeanMetadata(response.getClass(), version);
            ByteBuf bodyBuf;
            if (bodyMetadata != null) {
                bodyBuf = PooledByteBufAllocator.DEFAULT.heapBuffer(bodyMetadata.getLength(), 5242880);
                bodyMetadata.encode(bodyBuf, response);
            } else {
                bodyBuf = Unpooled.EMPTY_BUFFER;
                log.info("未找到对应的BeanMetadata[{}]", response.getClass());
            }

            int totalLength = bodyBuf.readableBytes();
            int length = 1000;
            log.info("总长度：{}", totalLength);
            if (totalLength > length + 20) {
                int packageTotal = (int)Math.ceil((double)totalLength / (double)length);
                response.getHeader().setSubpackage(true);
                response.getHeader().setPackageTotal(packageTotal);

                for(int packageNo = 1; packageNo <= packageTotal; ++packageNo) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException var19) {
                        InterruptedException e = var19;
                        e.printStackTrace();
                    }

                    response.getHeader().setPackageNo(packageNo);
                    int bodyLength = totalLength - length * (packageNo - 1) > length ? length : totalLength - length * (packageNo - 1);
                    response.getHeader().setBodyLength(bodyLength);
                    log.info("第{}包", packageNo);
                    ctx.writeAndFlush(response);
                }
            } else {
                ctx.writeAndFlush(response);
            }

            log.info("msgId:{}", request.getMarkId());
        }

         */

        if (response != null) {
            // 安全的日志记录
            log.info("response:{}", response.toString().replaceAll("(?s)(\\{.*})", "{...}"));

            int version = response.getHeader().getVersionNo();
            BeanMetadata bodyMetadata = MessageHelper.getBeanMetadata(response.getClass(), version);
            ByteBuf bodyBuf = null;
            try {
                if (bodyMetadata != null) {
                    bodyBuf = PooledByteBufAllocator.DEFAULT.heapBuffer(bodyMetadata.getLength(), 5242880);
                    bodyMetadata.encode(bodyBuf, response);
                } else {
                    bodyBuf = Unpooled.EMPTY_BUFFER;
                    log.info("未找到对应的BeanMetadata[{}]", response.getClass());
                }

                int totalLength = bodyBuf.readableBytes();
                int length = 1000;
                log.info("总长度：{}", totalLength);

                if (totalLength > length + 20) {
                    int packageTotal = (int) Math.ceil((double) totalLength / (double) length);
                    response.getHeader().setSubpackage(true);
                    response.getHeader().setPackageTotal(packageTotal);

                    CompletableFuture<Void> future = CompletableFuture.completedFuture(null);
                    for (int packageNo = 1; packageNo <= packageTotal; ++packageNo) {
                        final int finalPackageNo = packageNo;
                        AbstractMessage finalResponse = response;
                        future = future.thenRunAsync(() -> {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException e) {
                                log.error("Interrupted while sleeping", e);
                            }
                            finalResponse.getHeader().setPackageNo(finalPackageNo);
                            int bodyLength = totalLength - length * (finalPackageNo - 1) > length ? length : totalLength - length * (finalPackageNo - 1);
                            finalResponse.getHeader().setBodyLength(bodyLength);
                            log.info("第{}包", finalPackageNo);
                            ctx.writeAndFlush(finalResponse);
                        });
                    }
                    future.join();
                } else {
                    ctx.writeAndFlush(response);
                }
                log.info("msgId:{}", request.getMarkId());
            } finally {
                // 确保 ByteBuf 资源被正确释放
                if (bodyBuf != null && bodyBuf != Unpooled.EMPTY_BUFFER) {
                    bodyBuf.release();
                }
            }
        }

    }

    public void channelActive(ChannelHandlerContext ctx) {
        Channel channel = ctx.channel();
        Session session = this.sessionManager.newSession(channel);
        channel.attr(Session.KEY).set(session);
        MsgUtils.checkMsg(ctx);
        log.info("channel:{}", session.getChannel());
        log.info(">>>>>终端连接{}", session);
        TcpClientUtils.setCtx(ctx);
    }

    public void channelInactive(ChannelHandlerContext ctx) {
        Session session = (Session)ctx.channel().attr(Session.KEY).get();
        session.invalidate();
        log.info("<<<<<断开连接{}", session);
    }

    public void exceptionCaught(ChannelHandlerContext ctx, Throwable e) {
        Session session = (Session)ctx.channel().attr(Session.KEY).get();
        session.invalidate();
        log.info("<<<<<发生异常" + session, e);
    }

    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) {
        log.info("超时未收到消息了！");
        Session session = ctx.channel().attr(Session.KEY).get();
        session.invalidate();
    }

}

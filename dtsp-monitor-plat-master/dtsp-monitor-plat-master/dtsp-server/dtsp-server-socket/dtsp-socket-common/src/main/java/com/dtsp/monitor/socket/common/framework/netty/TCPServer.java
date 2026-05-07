package com.dtsp.monitor.socket.common.framework.netty;

import cn.hutool.core.thread.ThreadUtil;
import com.dtsp.monitor.socket.common.framework.codec.DelimiterBasedFrameDecoder;
import com.dtsp.monitor.socket.common.framework.codec.LengthFieldAndDelimiterFrameDecoder;
import com.dtsp.monitor.socket.common.framework.codec.MessageDecoderWrapper;
import com.dtsp.monitor.socket.common.framework.codec.MessageEncoderWrapper;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioChannelOption;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.timeout.IdleStateHandler;
import io.netty.util.NettyRuntime;
import io.netty.util.concurrent.Future;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 上午11:34
 * @Version 1.0
 */

public class TCPServer {
    private static final Logger log = LoggerFactory.getLogger(TCPServer.class);
    private volatile boolean isRunning = false;
    private EventLoopGroup bossGroup = null;
    private EventLoopGroup workerGroup = null;
    private String name;
    private NettyConfig config;

    public TCPServer(String name, NettyConfig config) {
        this.name = name;
        this.config = config;
    }

    private void startInternal() {
        try {
            this.bossGroup = new NioEventLoopGroup(NettyRuntime.availableProcessors() * 2);
            this.workerGroup = new NioEventLoopGroup(NettyRuntime.availableProcessors() * 2);
            ServerBootstrap bootstrap = new ServerBootstrap();
            bootstrap.channel(NioServerSocketChannel.class);
            bootstrap.group(this.bossGroup, this.workerGroup);
            System.out.println(TCPServer.this.config.adapter);
            ((ServerBootstrap)((ServerBootstrap)((ServerBootstrap)bootstrap
                    .option(NioChannelOption.SO_BACKLOG, 20480))
                    .option(NioChannelOption.SO_REUSEADDR, true))
                    .option(NioChannelOption.RCVBUF_ALLOCATOR, new FixedRecvByteBufAllocator(65535)))
                    .childOption(NioChannelOption.TCP_NODELAY, true)
                    .childHandler(new ChannelInitializer<NioSocketChannel>() {
                public void initChannel(NioSocketChannel channel) {
                    channel.pipeline()
                            //  第二个参数规定指定的秒数内没有读操作时将触发事件，第三个参数规定指定的秒数内没有写操作时将触发事件
                            .addLast(new IdleStateHandler(10L, 0L, 0L, TimeUnit.MINUTES))
                            .addLast("frameDecoder", frameDecoder())
                            .addLast("decoder", new MessageDecoderWrapper(TCPServer.this.config.decoder))
                            .addLast("encoder", new MessageEncoderWrapper(TCPServer.this.config.encoder, TCPServer.this.config.delimiter[TCPServer.this.config.delimiter.length - 1].getValue()))
                            .addLast("adapter", TCPServer.this.config.adapter);
                }
            });
            ChannelFuture channelFuture = bootstrap.bind(this.config.port).sync();
            log.warn("==={}启动成功, port={}===", this.name, this.config.port);
            channelFuture.channel().closeFuture().sync();
        } catch (Exception var6) {
            Exception e = var6;
            log.warn("==={}出现异常, port={}===", e);
        } finally {
            this.stop();
        }

    }

    public ByteToMessageDecoder frameDecoder() {
        return (ByteToMessageDecoder)(this.config.lengthField == null ?
                new DelimiterBasedFrameDecoder(this.config.maxFrameLength, this.config.delimiter) :
                new LengthFieldAndDelimiterFrameDecoder(this.config.maxFrameLength,
                        this.config.lengthField,
                        this.config.delimiter));
    }

    public synchronized void start() {
        if (this.isRunning) {
            log.warn("==={}已经启动, port={}===", this.name, this.config.port);
        } else {
            this.isRunning = true;
            /*
            (new Thread(() -> {
                this.startInternal();
            })).start();
             */
            ThreadUtil.execAsync(this::startInternal);
        }
    }

    public synchronized void stop() {
        if (!this.isRunning) {
            log.warn("==={}已经停止, port={}===", this.name, this.config.port);
        }

        this.isRunning = false;
        Future future = this.bossGroup.shutdownGracefully();
        if (!future.isSuccess()) {
            log.warn("bossGroup 无法正常停止", future.cause());
        }

        future = this.workerGroup.shutdownGracefully();
        if (!future.isSuccess()) {
            log.warn("workerGroup 无法正常停止", future.cause());
        }

        log.warn("==={}已经停止, port={}===", this.name, this.config.port);
    }
}

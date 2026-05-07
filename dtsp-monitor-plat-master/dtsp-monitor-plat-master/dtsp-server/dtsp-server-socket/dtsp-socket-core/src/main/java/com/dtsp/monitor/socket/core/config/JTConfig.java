package com.dtsp.monitor.socket.core.config;

import com.dtsp.monitor.socket.common.framework.codec.Delimiter;
import com.dtsp.monitor.socket.common.framework.codec.MessageDecoder;
import com.dtsp.monitor.socket.common.framework.codec.MessageEncoder;
import com.dtsp.monitor.socket.common.framework.mvc.HandlerMapping;
import com.dtsp.monitor.socket.common.framework.mvc.SpringHandlerMapping;
import com.dtsp.monitor.socket.common.framework.netty.NettyConfig;
import com.dtsp.monitor.socket.common.framework.netty.TCPServer;
import com.dtsp.monitor.socket.common.framework.session.MessageManager;
import com.dtsp.monitor.socket.common.framework.session.SessionListener;
import com.dtsp.monitor.socket.common.framework.session.SessionManager;
import com.dtsp.monitor.socket.common.protocol.codec.JTMessageDecoder;
import com.dtsp.monitor.socket.common.protocol.codec.JTMessageEncoder;
import com.dtsp.monitor.socket.core.endpoint.JTHandlerInterceptor;
import com.dtsp.monitor.socket.core.endpoint.JTMultiPacketListener;
import com.dtsp.monitor.socket.core.endpoint.JTSessionListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 上午9:36
 * @Version 1.0
 */
@Slf4j
@Configuration
public class JTConfig { //implements InitializingBean, DisposableBean
    @Value("${tcp.server.port:6585}")
    private int port;
    @Autowired
    private TCPServer jt808Server;

    @Bean
    public TCPServer jt808Server() {
        NettyConfig jtConfig = NettyConfig.custom()
                .setPort(this.port)
                .setMaxFrameLength(1048)
                .setDelimiters(new Delimiter[]{new Delimiter(new byte[]{126})})
                .setDecoder(this.messageDecoder())
                .setEncoder(this.messageEncoder())
                .setSessionManager(this.sessionManager())
                .setHandlerMapping(this.handlerMapping())
                .setHandlerInterceptor(this.handlerInterceptor())
                .setMultiPacketListener(this.multiPacketListener())
                .build();
        log.info("----------808服务端------------");
        return new TCPServer("808服务", jtConfig);
    }

    @Bean
    public MessageDecoder messageDecoder() {
        return new JTMessageDecoder("com.dtsp.monitor.socket.common.protocol");
    }

    @Bean
    public MessageEncoder messageEncoder() {
        return new JTMessageEncoder("com.dtsp.monitor.socket.common.protocol");
    }

    @Bean
    public MessageManager messageManager() {
        return new MessageManager(this.sessionManager());
    }

    @Bean
    public SessionManager sessionManager() {
        return new SessionManager(this.sessionListener());
    }

    @Bean
    public SessionListener sessionListener() {
        return new JTSessionListener();
    }

    @Bean
    public HandlerMapping handlerMapping() {
        return new SpringHandlerMapping();
    }

    @Bean
    public JTHandlerInterceptor handlerInterceptor() {
        return new JTHandlerInterceptor();
    }

    @Bean
    public JTMultiPacketListener multiPacketListener() {
        return new JTMultiPacketListener(10);
    }


    public void afterPropertiesSet() {
        //this.jt808Server.start();
    }

    public void destroy() {
        //this.jt808Server.stop();
    }


    @PostConstruct
    private void autoStartup() {
        try {
            this.jt808Server.start();
        } catch (Exception ex) {
            log.error("SocketServer启动失败", ex);
        }
    }

    @PreDestroy
    private void autoStop() {
        this.jt808Server.stop();
    }

}

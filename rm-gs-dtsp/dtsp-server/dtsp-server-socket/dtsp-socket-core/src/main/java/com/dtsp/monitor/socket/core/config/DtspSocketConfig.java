package com.dtsp.monitor.socket.core.config;

import com.dtsp.monitor.socket.core.decoder.DecodeMessageProtocol;
import com.dtsp.monitor.socket.core.handler.DeviceSocketProcessor;
import lombok.extern.slf4j.Slf4j;
import org.smartboot.socket.extension.plugins.StreamMonitorPlugin;
import org.smartboot.socket.transport.AioQuickServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

/**
 * @version v1.0
 * @ClassName: SmartSocketConfig
 * @Description: TODO
 * @Author: mlx99
 * @Date: 2022/8/16 10:38
 */
@Slf4j
@Configuration
public class DtspSocketConfig {

    /**
     * 端口号
     */
    @Value("${smart-socket.port:6789}")
    private int port;

    @Autowired
    private DecodeMessageProtocol messageProtocol;

    /**
     * smart-socket 启动服务
     */
    @Bean
    public void start()  {
        try {

            DeviceSocketProcessor processor = new DeviceSocketProcessor();
            //码流插件，用于监控返回数据的字节数，是否分包等
            processor.addPlugin(new StreamMonitorPlugin<>());
            // 1.定义服务
            AioQuickServer server = new AioQuickServer(port, messageProtocol, processor)
                    .setBannerEnabled(false)
                    //启用低内存模式
                    .setLowMemory(true)
                    .setThreadNum(Runtime.getRuntime().availableProcessors() + 1)
                    //重新设置单个内存块大小
                    .setWriteBuffer(1024*4, 512);

            // 添加UDP支持
            /*UdpChannel udpBootstrap = new UdpBootstrap(messageProtocol, processor)
                    .setBannerEnabled(false)
                    .setReadBufferSize(1024*4)
                    .open(port);*/

            //内存池监控插件
            //processor.addPlugin(new BufferPageMonitorPlugin<>(server, 10));
            //网络监控插件，监控连接数、流量、消息处理情况。
            //processor.addPlugin(new MonitorPlugin<>(5));

            // 2.启动服务
            server.start();
            log.info("tcp服务启动完成-->{}", port);
        } catch (IOException e) {
            log.error("TCP服务 启动错误  停止服务");
            log.error(e.toString());
            System.exit(0);
        }
    }

}

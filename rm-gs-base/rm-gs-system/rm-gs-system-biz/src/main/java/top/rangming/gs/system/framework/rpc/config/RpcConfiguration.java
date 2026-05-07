package top.rangming.gs.system.framework.rpc.config;

import top.rangming.gs.infra.api.config.ConfigApi;
import top.rangming.gs.infra.api.file.FileApi;
import top.rangming.gs.infra.api.websocket.WebSocketSenderApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(value = "systemRpcConfiguration", proxyBeanMethods = false)
@EnableFeignClients(clients = {FileApi.class, WebSocketSenderApi.class, ConfigApi.class})
public class RpcConfiguration {
}

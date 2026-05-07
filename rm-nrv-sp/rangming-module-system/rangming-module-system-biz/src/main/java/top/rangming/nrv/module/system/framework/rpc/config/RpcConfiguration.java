package top.rangming.nrv.module.system.framework.rpc.config;

import top.rangming.nrv.module.infra.api.config.ConfigApi;
import top.rangming.nrv.module.infra.api.file.FileApi;
import top.rangming.nrv.module.infra.api.websocket.WebSocketSenderApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(value = "systemRpcConfiguration", proxyBeanMethods = false)
@EnableFeignClients(clients = {FileApi.class, WebSocketSenderApi.class, ConfigApi.class})
public class RpcConfiguration {
}

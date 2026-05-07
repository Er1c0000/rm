package top.rangming.nrv.module.bpm.framework.rpc.config;

import top.rangming.nrv.module.system.api.dept.DeptApi;
import top.rangming.nrv.module.system.api.dept.PostApi;
import top.rangming.nrv.module.system.api.dict.DictDataApi;
import top.rangming.nrv.module.system.api.permission.PermissionApi;
import top.rangming.nrv.module.system.api.permission.RoleApi;
import top.rangming.nrv.module.system.api.sms.SmsSendApi;
import top.rangming.nrv.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(value = "bpmRpcConfiguration", proxyBeanMethods = false)
@EnableFeignClients(clients = {RoleApi.class, DeptApi.class, PostApi.class, AdminUserApi.class, SmsSendApi.class, DictDataApi.class,
        PermissionApi.class})
public class RpcConfiguration {
}

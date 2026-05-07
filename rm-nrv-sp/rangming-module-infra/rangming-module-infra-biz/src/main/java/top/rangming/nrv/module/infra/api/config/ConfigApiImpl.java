package top.rangming.nrv.module.infra.api.config;

import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.module.infra.dal.dataobject.config.ConfigDO;
import top.rangming.nrv.module.infra.service.config.ConfigService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class ConfigApiImpl implements ConfigApi {

    @Resource
    private ConfigService configService;

    @Override
    public CommonResult<String> getConfigValueByKey(String key) {
        ConfigDO config = configService.getConfigByKey(key);
        return success(config != null ? config.getValue() : null);
    }

}

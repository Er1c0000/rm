package top.rangming.nrv.framework.idempotent.config;

import top.rangming.nrv.framework.idempotent.core.aop.IdempotentAspect;
import top.rangming.nrv.framework.idempotent.core.keyresolver.impl.DefaultIdempotentKeyResolver;
import top.rangming.nrv.framework.idempotent.core.keyresolver.impl.ExpressionIdempotentKeyResolver;
import top.rangming.nrv.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import top.rangming.nrv.framework.idempotent.core.keyresolver.impl.UserIdempotentKeyResolver;
import top.rangming.nrv.framework.idempotent.core.redis.IdempotentRedisDAO;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import top.rangming.nrv.framework.redis.config.RangmingRedisAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

@AutoConfiguration(after = RangmingRedisAutoConfiguration.class)
public class RangmingIdempotentConfiguration {

    @Bean
    public IdempotentAspect idempotentAspect(List<IdempotentKeyResolver> keyResolvers, IdempotentRedisDAO idempotentRedisDAO) {
        return new IdempotentAspect(keyResolvers, idempotentRedisDAO);
    }

    @Bean
    public IdempotentRedisDAO idempotentRedisDAO(StringRedisTemplate stringRedisTemplate) {
        return new IdempotentRedisDAO(stringRedisTemplate);
    }

    // ========== 各种 IdempotentKeyResolver Bean ==========

    @Bean
    public DefaultIdempotentKeyResolver defaultIdempotentKeyResolver() {
        return new DefaultIdempotentKeyResolver();
    }

    @Bean
    public UserIdempotentKeyResolver userIdempotentKeyResolver() {
        return new UserIdempotentKeyResolver();
    }

    @Bean
    public ExpressionIdempotentKeyResolver expressionIdempotentKeyResolver() {
        return new ExpressionIdempotentKeyResolver();
    }

}

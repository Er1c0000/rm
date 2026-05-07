package top.rangming.nrv.module.nrv.admin.config;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.DynamicTableNameInnerInterceptor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import top.rangming.nrv.framework.mybatis.core.util.MyBatisUtils;

@Configuration
public class DynamicTableNameConfig {

    @Bean
    public DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor(MybatisPlusInterceptor interceptor) {
        DynamicTableNameInnerInterceptor dynamicInterceptor = new DynamicTableNameInnerInterceptor();
        dynamicInterceptor.setTableNameHandler((sql, tableName) -> {
            if ("order_progress".equals(tableName)) {
                System.out.println("动态表名拦截器触发, table=" + tableName);
                String suffix = TableNameContext.getSuffix();
                if (suffix != null && !suffix.isEmpty()) {
                    return tableName + "_" + suffix;
                }
                return tableName;
            }
            return tableName;
        });

        // 加入已经存在的 interceptor 链首位
        MyBatisUtils.addInterceptor(interceptor, dynamicInterceptor, 0);

        return dynamicInterceptor;
    }
}


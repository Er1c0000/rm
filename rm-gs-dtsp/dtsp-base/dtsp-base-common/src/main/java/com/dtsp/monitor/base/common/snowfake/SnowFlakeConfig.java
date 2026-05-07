package com.dtsp.monitor.base.common.snowfake;

import com.dtsp.monitor.base.common.utils.NetUtils;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.RandomUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Iterator;

@Component
@ConfigurationProperties(
        prefix = "snowflake"
)
public class SnowFlakeConfig {
    @Value("${spring.application.name:}")
    private String appName;
    private Long workerId = 13L;
    private Long dataCenterId = 0L;
    private static final Logger LOGGER = LoggerFactory.getLogger(SnowFlakeConfig.class);

    public SnowFlakeConfig() {
    }

    @PostConstruct
    public void setUp() {
        try {
            String hostAddress = "";
            if (CollectionUtils.isNotEmpty(NetUtils.getLocalHostIpAddr())) {
                Iterator var2 = NetUtils.getLocalHostIpAddr().iterator();

                while(var2.hasNext()) {
                    String host = (String)var2.next();
                    if (!"127.0.0.1".equals(host) && !host.startsWith("192")) {
                        hostAddress = host;
                        break;
                    }
                }
            }

            LOGGER.info("SnowFlake:[hostAddress]={}", hostAddress);
            if (StringUtils.isBlank(hostAddress)) {
                this.workerId = RandomUtils.nextLong(0L, 31L);
                return;
            }

            int[] ints = StringUtils.toCodePoints(hostAddress);
            int sum = 0;
            int[] var4 = ints;
            int var5 = ints.length;
            int var6 = 0;

            while(true) {
                if (var6 >= var5) {
                    this.workerId = (long)(sum % 32);
                    break;
                }

                int b = var4[var6];
                sum += b;
                ++var6;
            }
        } catch (Exception var8) {
            throw new RuntimeException(var8);
        }

        LOGGER.info("SnowFlake:[workerId:{} from ip address tail, dataCenterId:{} from apollo] of micro service [{}] has been initialized.", new Object[]{this.workerId, this.dataCenterId, this.appName == null ? "" : this.appName.toUpperCase()});
    }

    public Long getWorkerId() {
        return this.workerId;
    }

    public void setWorkerId(Long workerId) {
        this.workerId = workerId;
    }

    public Long getDataCenterId() {
        return this.dataCenterId;
    }

    public void setDataCenterId(Long dataCenterId) {
        this.dataCenterId = dataCenterId;
    }
}

package com.dtsp.monitor.data.system.pub.utils;

import com.dtsp.monitor.base.common.snowfake.SnowFlakeIdGenerateInvoker;
import com.dtsp.monitor.base.common.utils.uuid.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class GenerateNoUtil {
    @Autowired
    private SnowFlakeIdGenerateInvoker snowFlakeIdGenerateInvoker;

    public static String generate16BitUUID() {
        UUID uuid = UUID.randomUUID();
        // 将UUID编码为一串数字，然后取其左边的16位
        String hexUUID = Long.toHexString(uuid.getMostSignificantBits())
                + Long.toHexString(uuid.getLeastSignificantBits());
        return hexUUID.substring(0, 16).toUpperCase();
    }

    public static String generate16BitUUID(String pre) {
        UUID uuid = UUID.randomUUID();
        // 将UUID编码为一串数字，然后取其左边的16位
        String hexUUID = Long.toHexString(uuid.getMostSignificantBits())
                + Long.toHexString(uuid.getLeastSignificantBits());
        return pre + hexUUID.substring(0, 16).toUpperCase();
    }

   /* public static String generate16BitUUID(String pre, int legnth) {
        UUID uuid = UUID.randomUUID();
        // 将UUID编码为一串数字，然后取其左边的16位
        String hexUUID = Long.toHexString(uuid.getMostSignificantBits())
                + Long.toHexString(uuid.getLeastSignificantBits());
        return pre + hexUUID.substring(0, legnth).toUpperCase();
    }*/

    public String generateNum(String pre) {
        Long id = this.nextId();
        String getNo = pre + id.toString().substring(0, 14);
        log.debug("统一获取编号：{}", getNo);
        return getNo;
    }

    public Long nextId() {
        return (Long) snowFlakeIdGenerateInvoker.nextId();
    }
}

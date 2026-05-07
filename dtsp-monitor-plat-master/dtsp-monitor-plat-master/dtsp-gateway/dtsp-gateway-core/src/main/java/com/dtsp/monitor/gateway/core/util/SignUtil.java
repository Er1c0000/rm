package com.dtsp.monitor.gateway.core.util;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.MD5;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * @Description TODO    签名工具
 * @Author mlx99
 * @Date 2024/6/23 下午9:19
 * @Version 1.0
 */
@Component
public class SignUtil {


    private static final Logger log = LoggerFactory.getLogger(SignUtil.class);

    public boolean checkSign(Map<String, Object> params, String sign, String timestamp, String appId){

        String localSign = getSign(params, timestamp, appId);
        boolean bo = sign.equals(localSign);
        if(!bo){
            log.error("请求报文签名结果：{}，服务端签名结果：{}", sign, localSign);
        }
        return bo;
    }


    public String getSign(Map<String, Object> params, String timestamp, String appId){

        Map<String, Object> treeMap = new TreeMap<>();
        treeMap.putAll(params);

        String befSign = treeMap.entrySet().stream().map(m->{
            return m.getKey()+"="+m.getValue();
        }).collect(Collectors.joining("&"));
        String secret = "obl14qkucsl4ypzgtw6elh9ajjz1ble8";
        String befSignStr = befSign + timestamp + secret;
        log.info(befSignStr);
        String sign = MD5.create().digestHex(befSignStr).toUpperCase();
        return sign;
    }

    public static void main(String[] args) {
        System.out.println(RandomUtil.randomString(32));
    }

}

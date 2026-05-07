package com.dtsp.monitor.socket.core.service.impl;

import com.dtsp.monitor.socket.core.entity.MessageData;
import com.dtsp.monitor.socket.core.service.IRecHandlerService;
import com.dtsp.monitor.socket.core.utils.HexUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @version v1.0
 * @ClassName: SignInServiceImpl
 * @Description: TODO   签到处理
 * @Author: mlx99
 * @Date: 2022/8/18 14:36
 */
@Slf4j
@Service
public class HeartServiceImpl implements IRecHandlerService {



    @Override
    public MessageData actionHandler(String termNo, MessageData data) {



        //设置缓存
        byte [] ret = HexUtils.decodeHex("00");
        data.setData(ret);
        return data.created();
    }

    @Override
    public String cmd() {
        log.info("执行指令[OCOM_HREAT]");
        return "OCOM_HREAT";
    }


}

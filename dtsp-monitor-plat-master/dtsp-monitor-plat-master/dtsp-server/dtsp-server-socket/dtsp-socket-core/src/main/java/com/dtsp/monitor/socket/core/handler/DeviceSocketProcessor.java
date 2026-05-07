package com.dtsp.monitor.socket.core.handler;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.dtsp.monitor.socket.core.entity.MessageProtocol;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.smartboot.socket.StateMachineEnum;
import org.smartboot.socket.extension.processor.AbstractMessageProcessor;
import org.smartboot.socket.transport.AioSession;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @version v1.0
 * @ClassName: SmartSocketProcessor
 * @Description: TODO
 * @Author: mlx99
 * @Date: 2022/8/16 14:58
 */
@Slf4j
@Component
public class DeviceSocketProcessor extends AbstractMessageProcessor<List<MessageProtocol>> {

    /**
     * 存放所有的客户端
     */
    private static Map<String, AioSession> sessionMap = new ConcurrentHashMap<>();

    @SneakyThrows
    public void process0(AioSession session, List<MessageProtocol> msgList) {
        msgList.parallelStream().forEach(msg->{
            try {
                MessageProtocolHandler messageProtocolHandler = SpringUtil.getBean(MessageProtocolHandler.class);
                messageProtocolHandler.handler(session, msg);
            } catch (Exception e) {
                e.printStackTrace();
                log.info("处理异常：{}", e.toString());
            }
        });

    }


    public void stateEvent0(AioSession session, StateMachineEnum stateMachineEnum, Throwable throwable) {
        //log.info(stateMachineEnum.name());
        switch (stateMachineEnum) {
            case NEW_SESSION:
                log.info("客户端:{} 建立连接", session.getSessionID());
                put(session);
                break;
            case SESSION_CLOSED:
                log.info("客户端:{} 断开连接", session.getSessionID());
                remove(session);
                break;
            case PROCESS_EXCEPTION:
                log.info("业务处理异常:{}", throwable.getMessage());

                //MessageSendHandler.toClients(session, msg);
                break;
            case DECODE_EXCEPTION:
                log.info("协议解码异常,请检查报文是否正确");
                break;
            default:

                break;
        }
    }

    private void put(AioSession session){
        sessionMap.put(session.getSessionID(), session);
    }

    private void remove(AioSession session){
        sessionMap.remove(session.getSessionID());
    }

    //@Scheduled(fixedDelay = 5 * 1000)
    public void sysInit() {
        MessageProtocolHandler.termMap.entrySet().stream().forEach(d->{
            if(ObjectUtil.isEmpty(sessionMap.get(d.getValue()))){
                MessageProtocolHandler.termMap.remove(d);
            }
        });
        log.info(">>>>>>>>>>>>>>>当前TCP连接数："+ sessionMap.size());
        log.info(">>>>>>>>>>>>>>>>>>>当前设备连接数："+ MessageProtocolHandler.termMap.size());
    }
}

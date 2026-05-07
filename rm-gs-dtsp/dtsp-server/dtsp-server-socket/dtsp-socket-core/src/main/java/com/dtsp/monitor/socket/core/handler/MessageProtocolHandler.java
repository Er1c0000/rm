package com.dtsp.monitor.socket.core.handler;

import cn.hutool.core.util.HexUtil;
import com.dtsp.monitor.socket.core.entity.MessageData;
import com.dtsp.monitor.socket.core.entity.MessageProtocol;
import com.dtsp.monitor.socket.core.service.IRecHandlerService;
import com.dtsp.monitor.socket.core.utils.HexUtils;
import com.dtsp.monitor.socket.core.utils.SignUtil;
import com.dtsp.monitor.socket.core.utils.StrUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.smartboot.socket.transport.AioSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @version v1.0
 * @ClassName: MessageProtocolHandler
 * @Description: TODO   业务处理
 * @Author: mlx99
 * @Date: 2023/2/27 13:10
 */
@Slf4j
@Service
public class MessageProtocolHandler {
    /**
     * 存放所有的客户端
     */
    public static Map<String, String> termMap = new ConcurrentHashMap<>();


    @Autowired
    private List<IRecHandlerService> recHandlerServices;



    @SneakyThrows
    @Async("shThreadPool")
    public void handler(AioSession session, MessageProtocol msg) {
        String termNo = HexUtil.encodeHexStr(msg.getAddr());
        log.info("获取客户端{}的消息--->{}", termNo,  msg.getString());
        termMap.put(termNo, session.getSessionID());
        byte [] data = msg.getData();
        log.debug("获取客户端{}的请求数据域--->{}", termNo, HexUtil.encodeHexStr(data));
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bais);
        byte[] cmd = new byte[2];
        dis.read(cmd);
        byte[] len = new byte[2];
        dis.read(len);
        Long length = HexUtil.hexToLong(HexUtil.encodeHexStr(len));
        byte[] body = new byte[length.intValue()];
        dis.read(body);
        //组装自定义功能报文对象
        MessageData messageData = MessageData.builder()
                .cmd(cmd)
                .len(len)
                .data(body)
                .build();
        log.debug("CMD->{}", HexUtil.encodeHexStr(cmd).toUpperCase());
        recHandlerServices.stream().forEach(action->{
            if(action.cmd().equals(HexUtil.encodeHexStr(cmd).toUpperCase())){
                log.info("获取客户端{}的操作指令--->{}", termNo, action.cmd());
                byte[] proData;
                try {
                    MessageData protocol = action.actionHandler(termNo, messageData);
                    proData = HexUtil.decodeHex(protocol.getString());
                    log.debug("data:{}", protocol.getString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //捕获所有异常，返回失败报文
                    log.info("处理异常：{}", e.toString());
                    messageData.setData(new byte[]{0x00, 0x03});
                    proData = HexUtil.decodeHex(messageData.created().getString());
                }
                log.debug("返回报文长度：{}", HexUtil.toHex(proData.length + 23));
                //byte[] b = hexToByteArray(HexUtil.toHex(proData.length + 23));
                byte[] b = HexUtils.decodeHex(StrUtils.toHexStr(Long.valueOf(proData.length + 23), 4));
                        /*if (b.length < 2) {
                            b = new byte[]{0x00, b[0]};
                        }*/
                msg.setLen(b);
                msg.setCode(new byte[]{0x02});
                msg.setData(proData);
                //String res = HexUtil.encodeHexStr(protocol.getData());
                byte[] sign = null;
                try {
                    sign = SignUtil.DES_content(msg);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                log.debug("sign:{}", HexUtil.encodeHexStr(sign));
                msg.setCrc(sign);
                log.debug("操作完成，返回消息:{}", msg.getString().toUpperCase());
                MessageSendHandler.toClients(session, msg);
            }else{
                log.info("未找到[{}]对应的指令功能模块", HexUtil.encodeHexStr(cmd));
            }
        });

    }
}

package com.dtsp.monitor.socket.core.handler;

import cn.hutool.core.util.HexUtil;
import com.dtsp.monitor.socket.core.entity.MessageProtocol;
import lombok.extern.slf4j.Slf4j;
import org.smartboot.socket.transport.AioSession;
import org.smartboot.socket.transport.WriteBuffer;

/**
 * @version v1.0
 * @ClassName: MessageSendHandler
 * @Description: TODO   消息发送
 * @Author: mlx99
 * @Date: 2022/8/18 10:25
 */
@Slf4j
public class MessageSendHandler{

    /**
     * 广播
     * @param session 客户端
     * @param protocol 推送消息
     */
    public static void toClients(AioSession session, MessageProtocol protocol) {
        try {
            WriteBuffer writeBuffer = session.writeBuffer();
            log.info("推送消息：{}：{}", HexUtil.encodeHexStr(protocol.getAddr()), protocol.getString());
            writeBuffer.write(protocol.getStx());
            writeBuffer.write(protocol.getLen());
            writeBuffer.write(protocol.getVersion());
            writeBuffer.write(protocol.getAddrType());
            writeBuffer.write(protocol.getAddr());
            writeBuffer.write(protocol.getCode());
            writeBuffer.write(protocol.getDataCode());
            writeBuffer.write(protocol.getSessionId());
            writeBuffer.write(protocol.getData());
            writeBuffer.write(protocol.getCrc());
            writeBuffer.write(protocol.getEtx());

            writeBuffer.flush();
        } catch (Exception e) {
            log.error("推送消息异常：{} ：", session.getSessionID(), e);
        }
    }

}

package com.dtsp.monitor.socket.core.decoder;

import cn.hutool.core.util.HexUtil;
import com.dtsp.monitor.socket.core.entity.MessageProtocol;
import com.dtsp.monitor.socket.core.utils.SignUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.smartboot.socket.Protocol;
import org.smartboot.socket.transport.AioSession;
import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/**
 * @version v1.0
 * @ClassName: StringProtocol
 * @Description: TODO 鑫奥康单片机消息解码
 * @Author: mlx99
 * @Date: 2022/8/16 10:45
 */

@Slf4j
@Component
public class DecodeMessageProtocol implements Protocol<List<MessageProtocol>> {

    /**
     * 协议开始的标准头长度：
     * 包头STX	2   CA AC
     * 数据长度	2		除包头包尾和终端数据长度本身所有数据的长度
     * 协议版本	1	01	为V1.00协议版本
     * 终端类型	1	01	0x01：终端类型为消费，其他值代表其他终端
     * 终端地址	4		设备硬件唯一ID，由生产部写死，不能更改（0x0043，0x0044命令时，此项为0）
     * 请求应答标识	1		0x01：请求
     * 0x02：应答
     * 包号	4	int	前高后低，应答的包号和请求的包号必须一致
     * SessionID	4	int	前高后低，每次签到获取一次SessionID，签到请求时的SessionID为4个字节的0（0x0043，0x0044命令时，此项为0）
     */
    public final int MIN_DATA_LEN = 2 + 2 + 1 + 1 + 4 + 1 + 4 + 4;

    // 数据解码协议的开始标志
    private static int START_TAIL = 0xCAAC;

    // 数据解码协议的结束标志
    private static int END_TAIL = 0xACCA;


    /**
     * 消息解码
     * @param readBuffer - 消息内容
     * @param session - 当前操作人身份
     */
    @SneakyThrows
    @Override
    public List<MessageProtocol> decode(ByteBuffer readBuffer, AioSession session) {
        // 可读长度必须大于基本长度
        int remaining = readBuffer.remaining();
        if (remaining >= MIN_DATA_LEN) {
            // 防止，客户端传来的数据过大
            if (remaining > 2048) {
                readBuffer.reset();
                return null;
            }
            /*byte[] request = new byte[remaining];
            readBuffer.get(request);
            log.info("请求报文："+ HexUtil.encodeHexStr(request).toUpperCase());
            // 标记读操作的指针
            readBuffer.mark();*/
            List<MessageProtocol> list = new ArrayList<>();
            unpack(readBuffer, list);
            return list;
        }else{
            log.debug("报文长度为[{}]小于最小长度限制[{}]", remaining, MIN_DATA_LEN);
            return null;
        }
    }


    /***
     * 解包：一次只处理一个包
     * @param buffer
     * @return
     */
    private void unpack(ByteBuffer buffer, List<MessageProtocol> list) throws Exception {
        //读取包头
        byte [] stx = new byte[2];
        buffer.get(stx);
        String start = HexUtil.encodeHexStr(stx);
        if (start.equals(HexUtil.toHex(START_TAIL))) {
            //读取数据长度
            byte[] len = new byte[2];
            buffer.get(len);
            //数据实际长度
            int length = HexUtil.hexToInt(HexUtil.encodeHexStr(len));
            //log.info("报文长度：{}", length);
            //协议版本
            byte[] version = new byte[1];
            buffer.get(version);

            //终端类型
            byte[] addrType = new byte[1];
            buffer.get(addrType);

            //终端地址
            byte[] addr = new byte[4];
            buffer.get(addr);

            //请求应答标识
            byte[] code = new byte[1];
            buffer.get(code);

            //包号
            byte[] dataCode = new byte[4];
            buffer.get(dataCode);

            //SessionID
            byte[] sessionId = new byte[4];
            buffer.get(sessionId);

            //计算数据域
            int i = length + 4 - MIN_DATA_LEN - 8;
            byte[] data = new byte[i];
            buffer.get(data);

            //校验位
            byte[] crc = new byte[8];
            buffer.get(crc);
            //结束位
            byte[] end = new byte[2];
            buffer.get(end);
            String ed = HexUtil.encodeHexStr(end);
            //判断结束符是否正常
            if (ed.equals(HexUtil.toHex(END_TAIL))) {
                buffer.mark();
                //封装自定义对象报文
                MessageProtocol po = MessageProtocol.builder()
                        .stx(stx)
                        .len(len)
                        .version(version)
                        .addrType(addrType)
                        .addr(addr)
                        .code(code)
                        .dataCode(dataCode)
                        .sessionId(sessionId)
                        .data(data)
                        .crc(crc)
                        .etx(end)
                        .build();

                byte [] sign = SignUtil.DES_content(po);
                if(HexUtil.encodeHexStr(crc).equalsIgnoreCase(HexUtil.encodeHexStr(sign))){
                    list.add(po);
                }else{
                    log.info("数据校验失败，收到：{}，本地：{}", HexUtil.encodeHexStr(crc), HexUtil.encodeHexStr(sign));
                }

                if(buffer.remaining() > 0) {
                    //byte[] last = new byte[buffer.remaining()];
                    //buffer.get(last);
                    //log.info("还存在未读取完成数据，放弃剩余包---->{}", HexUtil.encodeHexStr(last).toUpperCase());
                    //return null;
                    log.info("还存在未读取完成数据，继续读取......");
                    unpack(buffer, list);
                }
            } else {
                log.info("数据解码协议结束标志位:{} [错误!]，期待的结束标志位是：{}", ed, HexUtil.toHex(END_TAIL));
            }
        }else {
            log.info("数据解码协议开始标志位:{} [错误!]，期待的开始标志位是：{}", start,  HexUtil.toHex(START_TAIL));
        }
    }

}
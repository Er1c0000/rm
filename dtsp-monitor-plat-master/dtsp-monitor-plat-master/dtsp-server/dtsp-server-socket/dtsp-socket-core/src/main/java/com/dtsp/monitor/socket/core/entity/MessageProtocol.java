package com.dtsp.monitor.socket.core.entity;

import cn.hutool.core.util.HexUtil;
import com.dtsp.monitor.socket.core.annotation.FieldLength;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;

/**
 * @version v1.0
 * @ClassName: MessageProtocol
 * @Description: 总报文格式
 * @Author: mlx99
 * @Date: 2022/3/29 16:16
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageProtocol {

    @FieldLength(len = 2)
    private byte[] stx; // 包头STX，2个字节 CA AC
    @FieldLength(len = 2, getCls = Long.class)
    private byte[] len; // 长度，2 个字节，该命令数据的长度（除包头包尾和终端数据长度本身所有数据的长度）
    @FieldLength(len = 1)
    private byte[] version; // 协议版本，为V1.00协议版本
    @FieldLength(len = 1)
    private byte[] addrType; // 终端类型
    @FieldLength(len = 4)
    private byte[] addr; //4个字节 终端地址，设备硬件唯一ID，由生产部写死，不能更改（0x0043，0x0044命令时，此项为0）
    @FieldLength(len = 1)
    private byte[] code; // 请求应答标识，1个字节 0x01：请求 0x02：应答
    @FieldLength(len = 4)
    private byte[] dataCode; // 包号，4个字节  前高后低，应答的包号和请求的包号必须一致
    @FieldLength(len = 4)
    private byte[] sessionId; // 每次签到获取一次SessionID，签到请求时的SessionID为4个字节的0（0x0043，0x0044命令时，此项为0）

    private byte[] data; // 数据

    /***
     * （从协议版本到命令参数）的数据CRC16校验，采用DES加密算法，
     * 加密内容为（包号+CRC16校验码+密码）(密码由从协议版本到命令参数的异或和和累加和组成)共8个字节，
     * 接收到数据要先进行校验数据的合法性，若通过DES校验则为合法数据，反之为非法数据。
     */
    @FieldLength(len = 8)
    private byte[] crc; // 校验码，8个字节
    @FieldLength(len = 2)
    private byte[] etx; // 帧尾，2个字节, AC CA

    public String getString(){
        StringBuilder builder = new StringBuilder();
        // 获得类对象
        Class paramCls = this.getClass();
        Field[] fs = paramCls.getDeclaredFields();
        for(int i = 0; i < fs.length; i++)
        {
            Field f = fs[i];
            // 设置些属性是能够访问的
            f.setAccessible(true);
            // 获得此属性的值
            try {
                byte [] val = (byte[]) f.get(this);
                builder.append(HexUtil.encodeHexStr(val).toUpperCase());
            }catch (IllegalAccessException e){
                continue;
            }
        }
        return builder.toString();
    }

}

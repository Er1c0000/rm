package com.dtsp.monitor.socket.core.entity;

import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;

/**
 * @version v1.0
 * @ClassName: MessageProtocol
 * @Description: 鑫奥康数据域报文格式
 * @Author: mlx99
 * @Date: 2022/3/29 16:16
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageData {

    private byte[] cmd; // 命令类型，2个字节
    private byte[] len; // 长度，2 个字节

    private byte[] data; // 数据

    public String getString() {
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

    public MessageData created() {
        int len = this.data.length;
        String tt = HexUtil.toHex(len);
        String r = RandomUtil.randomString("0",4 - tt.length());
        String v = StrUtil.addSuffixIfNot(r,tt);
        byte [] b = HexUtil.decodeHex(v);
        this.setLen(b);
        return this;
    }

}

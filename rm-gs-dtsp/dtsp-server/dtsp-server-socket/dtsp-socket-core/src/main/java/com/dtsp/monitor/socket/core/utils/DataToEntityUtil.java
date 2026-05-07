package com.dtsp.monitor.socket.core.utils;

import cn.hutool.core.text.StrBuilder;
import cn.hutool.core.util.*;
import com.dtsp.monitor.socket.core.annotation.FieldLength;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @version v1.0
 * @ClassName: DataToEntityUtil
 * @Description: TODO   数据域转换工具
 * @Author: mlx99
 * @Date: 2022/3/30 17:34
 */
@Slf4j
public class DataToEntityUtil<T> {

    /**
    * @ProjectName:
    * @Description: TODO    请求报文转换对象实体
    * @Author: mlx99
    * @Date: 2022/3/31 11:39
    * @version v1.0
    */
    public static <T> T byteToEntity(byte [] data, Object obj) {
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bais);
        AtomicInteger num = new AtomicInteger(0);
        Arrays.stream(obj.getClass().getDeclaredFields()).forEach(d->{
            FieldLength fieldLength = d.getAnnotation(FieldLength.class);
            if(null != fieldLength){
                int len = fieldLength.len();
                //如果数据剩余长度少于当前属性定义长度，则重置当前字符长度
                int surCount = data.length - num.get();
                if(len > surCount){
                    //获取剩余全部字节数
                    len = surCount;
                }
                if(len > 0) {
                    num.addAndGet(len);
                    byte[] field = new byte[len];
                    try {
                        dis.read(field);
                        String val = HexUtil.encodeHexStr(field,false);
                        Class<?> type =  d.getType();
                        Object value = val;
                        if (type == Integer.class) {
                            int v = HexUtil.hexToInt(val);
                            value = String.valueOf(v);
                        }
                        if (type == Long.class) {
                            Long v = HexUtil.hexToLong(val);
                            value = String.valueOf(v);
                        }
                        if (type == LocalDate.class || type == LocalDateTime.class) {
                            StrBuilder builder = new StrBuilder();
                            for (int i = 0; i < val.length() - 1; i += 2) {
                                String t = val.substring(i, (i + 2));
                                //自动补0
                                int tt = HexUtil.hexToInt(t);
                                String v = String.format("%02d",tt);
                                builder.append(v);
                            }
                            String format = fieldLength.dateFormat();
                            //去掉前缀补零的情况
                            String date = StrUtil.removePrefix(builder.toString(),"00");
                            value = LocalDateTime.parse(date, DateTimeFormatter.ofPattern(format));
                        }
                        ReflectUtil.setFieldValue(obj, d.getName(), value);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        return (T)obj;
    }

    /**
    * @ProjectName:
    * @Description: TODO    下发报文转换
    * @Author: mlx99
    * @Date: 2022/4/2 16:41
    * @version v1.0
    */
    public static byte [] entityToByte(Object obj) {
        StringBuilder builder = new StringBuilder();
        Arrays.stream(obj.getClass().getDeclaredFields()).forEach(d->{
            FieldLength fieldLength = d.getAnnotation(FieldLength.class);
            if(null != fieldLength){
                boolean isNull = fieldLength.isNull();
                if(isNull) {
                    int len = fieldLength.len();
                    byte[] field = new byte[len];
                    Object value = ReflectUtil.getFieldValue(obj, d);
                    if (ObjectUtil.isNotEmpty(value)) {
                        String charset = fieldLength.chartset();
                        Class<?> type = d.getType();
                        if (type == Integer.class || type == Long.class) {
                            String v = HexUtil.toHex(Long.parseLong(value.toString())).toUpperCase();
                            if(len*2 > v.length()){
                                //长度不够，前面补0
                                if("0".equals(v)){
                                    v = RandomUtil.randomString("0",len*2);
                                }else{
                                    String r = RandomUtil.randomString("0",len*2 - v.length());
                                    v = StrUtil.addSuffixIfNot(r,v);
                                }
                            }
                            builder.append(v);
                        }
                        else if(type == LocalDate.class || type == LocalDateTime.class){

                            String format = fieldLength.dateFormat();
                            LocalDateTime dateTime = (LocalDateTime) value;
                            String time = dateTime.format(DateTimeFormatter.ofPattern(format));

                            StrBuilder builderTime = new StrBuilder();
                            for (int i = 0; i < time.length() - 1; i += 2) {
                                String t = time.substring(i, (i + 2));
                                //自动补0
                                String tt = HexUtil.toHex(Long.parseLong(t));
                                String v = String.format("%02d",tt);
                                builderTime.append(v);
                            }
                            String v = builderTime.toString();
                            String r = RandomUtil.randomString("0",len*2 - v.length());
                            v = StrUtil.addSuffixIfNot(r, v);
                            builder.append(v);
                        }
                        else{
                            //字符串类型数据
                            String v = HexUtil.encodeHexStr(value.toString(), CharsetUtil.charset(charset));
                            byte[] fieldValue = HexUtil.decodeHex(v.toCharArray());
                            for (int i = 0; i < fieldValue.length; i++) {
                                field[len - fieldValue.length + i] = fieldValue[i];
                            }
                            builder.append(HexUtil.encodeHexStr(field));
                        }
                    }
                }
            }else{
                Object value = ReflectUtil.getFieldValue(obj, d);
                builder.append(value);
            }
        });
        return HexUtil.decodeHex(builder.toString().toUpperCase().toCharArray());
    }


    public static String hex2Str(String hex) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < hex.length() - 1; i += 2) {
            String h = hex.substring(i, (i + 2));
            int decimal = Integer.parseInt(h, 16);
            sb.append((char) decimal);
        }
        return sb.toString();
    }

    /**
     * String明文转ASCII码hex字符串
     * 一个明文字符生成两个字符表示的16进制ASCII码
     * @param str
     * @return
     */
    public static String str2Hex(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            // 这里的第二个参数16表示十六进制
            sb.append(Integer.toString(c, 16));
        }
        return sb.toString();
    }

}

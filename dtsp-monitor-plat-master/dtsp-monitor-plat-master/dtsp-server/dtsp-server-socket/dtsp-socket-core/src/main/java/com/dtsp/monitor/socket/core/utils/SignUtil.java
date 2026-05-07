package com.dtsp.monitor.socket.core.utils;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.SecureUtil;
import com.google.common.primitives.Bytes;
import com.dtsp.monitor.socket.core.entity.MessageProtocol;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

/**
 * @version v1.0
 * @ClassName: SignUtil
 * @Description: TODO   鑫奥康-单片机-报文校验位工具
 * @Author: mlx99
 * @Date: 2022/8/22 15:47
 */
@Slf4j
public class SignUtil {

    private static byte[] deskey = { 0x00, 0x44, (byte) 0xC3, (byte) 0xD1, 0x23, 0x7C, (byte) 0xA2, 0x68 };

    public static byte[] DES_content(MessageProtocol packet) throws Exception {

        byte [] data = packet.getData();
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bais);
        byte[] cmd = new byte[2];
        dis.read(cmd);
        byte[] len = new byte[2];
        dis.read(len);
        Long length = HexUtil.hexToLong(HexUtil.encodeHexStr(len));
        byte[] body = new byte[length.intValue()];
        dis.read(body);

        //（从协议版本到命令参数）的数据CRC16校验
        byte[] crcs= Bytes.concat(packet.getVersion(),
                packet.getAddrType(),packet.getAddr(),packet.getCode(),
                packet.getDataCode(),packet.getSessionId(),
                cmd,len,body);
        log.debug("ctcs:{}", HexUtil.encodeHexStr(crcs));
        String crc16 = CRCUtils.getCRC3(crcs);
        log.debug("crc16:{}", crc16);
        byte[] crc = HexUtil.decodeHex(crc16);
        //(密码由从协议版本到命令参数的累加和和异或和组成)
        int sum = 0x00;//累加和
        int xor = 0x00;//异或和
        for (int i = 0; i < crcs.length; i++)
        {
            sum += crcs[i];
            xor ^= crcs[i];
        }
        byte[] sumB = HexUtil.decodeHex(HexUtil.toHex(sum));
        log.debug("sumB：{}", HexUtil.encodeHexStr(sumB));
        byte[] xorB = HexUtil.decodeHex(HexUtil.toHex(xor));
        log.debug("xorB：{}", HexUtil.encodeHexStr(xorB));
        byte[] pwd = new byte[] { xorB[xorB.length - 1], sumB[sumB.length - 1] };//密码
        log.debug("pwd：{}", HexUtil.encodeHexStr(pwd));
        //（包号+CRC16校验码+密码）
        byte[] desContent= Bytes.concat(packet.getDataCode(),crc,pwd);
        log.debug("加密前：{}", HexUtil.encodeHexStr(desContent));
        byte[] desSign =SecureUtil.des(deskey).encrypt(desContent);
        log.debug("加密后：{}", HexUtil.encodeHexStr(desSign));
        byte[] retSign = new byte[8];
        System.arraycopy(desSign, 0, retSign, 0, 8);
        log.debug("加密后：{}", HexUtil.encodeHexStr(retSign));
        return retSign;

    }

    public static void main(String[] args) throws Exception {
        String s = "010120045012020000000A00000000000100300000F2D48AB1000001220824151607000000000000030001000000000000000000000000000000000000000000000000";
        System.out.println(s.replace(" ",""));
        byte [] b = HexUtil.decodeHex(s);
        int sum = 0x00;//累加和
        int xor = 0x00;//异或和
        for (int i = 0; i < b.length; i++)
        {
            sum += b[i];
            xor ^= b[i];
        }
        byte[] sumB = HexUtil.decodeHex(HexUtil.toHex(sum));
        log.info("sumB：{}", HexUtil.encodeHexStr(sumB));
        byte[] xorB = HexUtil.decodeHex(HexUtil.toHex(xor));
        log.info("xorB：{}", HexUtil.encodeHexStr(xorB));
        byte[] pwd = new byte[] { xorB[xorB.length - 1], sumB[sumB.length - 1] };//密码
        log.info("pwd：{}", HexUtil.encodeHexStr(pwd));
        //（包号+CRC16校验码+密码）
        //log.info("-->：{}", HexUtil.toHex(CRC_XModem(b)));
        String crc16 = CRCUtils.getCRC3(b);
        log.info("crc16：{}", crc16);
        byte[] crc = HexUtil.decodeHex(crc16);
        log.info("crc：{}", HexUtil.encodeHexStr(crc));
        //（包号+CRC16校验码+密码）
        byte[] desContent= Bytes.concat(new byte []{0x00,0x00,0x00,0x0A},crc,pwd);
        log.info("加密前：{}", HexUtil.encodeHexStr(desContent));
        byte[] desSign =SecureUtil.des(deskey).encrypt(desContent);
        log.info("加密后：{}", HexUtil.encodeHexStr(desSign));

        byte[] d = new DES(deskey).encrypt(desContent);
        log.info("加密后1：{}", HexUtil.encodeHexStr(d));

        byte[] retSign = new byte[8];
        System.arraycopy(desSign, 0, retSign, 0, 8);
        log.info("加密后：{}", HexUtil.encodeHexStr(retSign));

    }

}

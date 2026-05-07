package com.dtsp.monitor.socket.common.framework.commons;

import cn.hutool.core.util.HexUtil;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.protocol.t808.*;
import org.apache.commons.lang3.StringUtils;

import java.util.*;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:59
 * @Version 1.0
 */

public class TcpServerUtils {
    //private static TCPClient client;
    public static Map<String, List<byte[]>> replayMsgMap = new HashMap();
    public static Map<String, List<byte[]>> packetMsgMap = new HashMap();

    public TcpServerUtils() {
    }

    public static void removeMsgByPhone(String phone) {
        if (!StringUtils.isEmpty(phone)) {
            Iterator var1 = replayMsgMap.keySet().iterator();

            String key;
            while(var1.hasNext()) {
                key = (String)var1.next();
                if (key.startsWith(phone)) {
                    replayMsgMap.remove(key);
                }
            }

            var1 = packetMsgMap.keySet().iterator();

            while(var1.hasNext()) {
                key = (String)var1.next();
                if (key.startsWith(phone)) {
                    packetMsgMap.remove(key);
                }
            }

        }
    }

    public static void setPacketMsgMap(AbstractHeader header, byte[] bytes) {
        String key = getPMsgKey(header);
        List<byte[]> list = new ArrayList();
        list.add(bytes);
        packetMsgMap.put(key, list);
    }

    public static void transPacketMsgMap(AbstractMessage msg) {
        if (isNeedReplay(msg)) {
            AbstractHeader header = msg.getHeader();
            String pKey = getPMsgKey(header);
            replayMsgMap.put(getMsgKey(msg), packetMsgMap.get(pKey));
            packetMsgMap.remove(pKey);
        }

    }

    public static void setReplayMsgMap(AbstractMessage msg, byte[] bytes) {
        if (isNeedReplay(msg)) {
            String key = getMsgKey(msg);
            System.out.println(key);
            List<byte[]> list = new ArrayList();
            list.add(bytes);
            replayMsgMap.put(key, list);
        }

    }

    private static void sendReplayMsgMap(AbstractMessage msg) {
        String key = getMsgKey(msg);
        System.out.println(key);
        if (replayMsgMap.containsKey(key)) {
            List<byte[]> list = (List)replayMsgMap.get(key);
            Iterator var3 = list.iterator();

            while(var3.hasNext()) {
                byte[] bytes = (byte[])var3.next();
                System.out.println("---------send-----------");
                System.out.println(HexUtil.encodeHexStr(bytes));
                //client.writeObject(bytes);
            }
        }

    }

    public static void rmMsgKey(String key) {
        replayMsgMap.remove(key);
    }

    private static String getMsgKey(AbstractMessage msg) {
        AbstractHeader header = msg.getHeader();
        return header.getMobileNo() + "_" + msg.getMarkId() + "_" + header.getSerialNo();
    }

    private static String getPMsgKey(AbstractHeader header) {
        return header.getMobileNo() + "_" + header.getMessageId() + "_" + header.getSerialNo();
    }

    private static boolean isNeedReplay(AbstractMessage msg) {
        if (contains(new String[]{"0x0100", "0x0003", "0x0102", "0x0200", "0x0900_0x0101", "0x0900_0x0102", "0x0900_0x0201", "0x0900_0x0202", "0x0900_0x0203", "0x0900_0x0305", "0x0900_0x0306"}, msg.getMarkId())) {
            //return true;
        }

        return false;
    }

    public static void replayMsg(AbstractMessage request, AbstractMessage response) {
        System.out.println("-------------------ok------------");
        if (isNeedReplay(request)) {
            switch (request.getMarkId()) {
                case "0x0100":
                    sendReplayMsgMap(request);
                    if (((T8100)response).getResultCode() == 0) {
                    }
                    break;
                case "0x0003":
                    if (((T0001)response).getResultCode() == 0) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0102":
                    if (((T0001)response).getResultCode() == 0) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0200":
                    if (((T0001)response).getResultCode() == 0) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0101":
                    if (((T8900_0900_coach_login_answer)response).getLoginResult() == 1) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0102":
                    if (((T8900_0900_coach_logout_answer)response).getLoginResult() == 1) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0201":
                    if (((T8900_0900_student_login_answer)response).getLoginResult() == 1) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0202":
                    if (((T8900_0900_student_logout_answer)response).getLoginResult() == 1) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0203":
                    if (((T0001)response).getResultCode() == 0) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0305":
                    if (((T8900_0900_photo_up_init_answer)response).getResult() == 0) {
                        sendReplayMsgMap(request);
                    }
                    break;
                case "0x0900_0x0306":
                    if (((T0001)response).getResultCode() == 0) {
                        sendReplayMsgMap(request);
                    }
            }

            rmMsgKey(getMsgKey(request));
        }

    }

    public static boolean contains(String[] stringArray, String source) {
        List<String> tempList = Arrays.asList(stringArray);
        return tempList.contains(source);
    }

   /* public static void setClient(TCPClient client1) {
        client = client1;
    }

    public static TCPClient getClient() {
        return client;
    }*/
}
package com.dtsp.monitor.socket.core.protocol;

import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import com.dtsp.monitor.socket.common.protocol.basics.BytesParameter;
import com.dtsp.monitor.socket.common.protocol.basics.Header;
import com.dtsp.monitor.socket.common.protocol.commons.transform.ParameterType;
import com.dtsp.monitor.socket.common.protocol.t808.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/5 上午9:07
 * @Version 1.0
 */
@Slf4j
public class JT808Beans {

    private static final LocalDateTime TIME = LocalDateTime.of(2020, 7, 7, 19, 23, 59);
    private static final String STR16 = "O8gYkVE6kfz8ec6Y";
    private static final Random R = new Random(1L);

    public static AbstractMessage H2019(AbstractMessage message, String phone, int serialNo) {
        Header header = new Header();
        Message type = (Message)message.getClass().getAnnotation(Message.class);
        if (type != null) {
            if (type.value()[0].indexOf("_") > -1) {
                String[] value = type.value()[0].split("_");
                header.setMessageId(Integer.parseInt(value[0].substring(2), 16));
            } else {
                header.setMessageId(Integer.parseInt(type.value()[0].substring(2), 16));
            }
        }

        header.setVersionNo(1);
        header.setMobileNo(phone);
        header.setSerialNo(serialNo);
        header.setEncryption(0);
        header.setVersion(true);
        header.setReserved(0);
        message.setHeader(header);
        return message;
    }

    public static T0A00_8A00 T0A00_8A00() {
        T0A00_8A00 bean = new T0A00_8A00();
        bean.setE(999);
        bean.setN(new byte[128]);
        return bean;
    }

    public static T0002 T0002() {
        T0002 bean = new T0002();
        return bean;
    }

    public static T8103 T8103(Map<String, Object> map) {
        T8103 bean = new T8103();
        ParameterType[] values = ParameterType.values();
        Map<String, String> paramMap = (Map)map.get("data");
        String msgId = "";
        int paramNum = 0;

        for(int i = 0; i < values.length; ++i) {
            ParameterType p = values[i];
            log.info("pid：{}", p.id);
            msgId = "0x" + StringUtils.leftPad(Integer.toHexString(p.id), 4, "0");
            log.info(msgId);
            if (!paramMap.containsKey(msgId)) {
                log.info("少了：{}", msgId);
            } else {
                String[] valueArr = ((String)paramMap.get(msgId)).split(",");

                for(int j = 0; j < valueArr.length; ++j) {
                    switch (p.type) {
                        case BYTE:
                        case WORD:
                        case DWORD:
                            bean.addParameter(new BytesParameter(p.id, Integer.valueOf(valueArr[j])));
                            log.info("Bean:{}", bean);
                            break;
                        default:
                            bean.addParameter(new BytesParameter(p.id, valueArr[j]));
                    }

                    ++paramNum;
                }
            }
        }

        bean.setTotal(paramNum);
        bean.setPacketNum(paramNum);
        return bean;
    }

    public static T8106 T8106(Map<String, Object> map) {
        T8106 bean = new T8106();
        List<String> hexArr = (List)map.get("data");
        log.info("hexArr:{}", hexArr.size());
        byte[] byteArr = Bytes.hexListToByte(hexArr);
        bean.setId(byteArr);
        log.info("hexArr:{}", bean.getTotal());
        return bean;
    }

    public static T8104 T8104(Map<String, Object> map) {
        T8104 bean = new T8104();
        return bean;
    }

    public static T8104 T8000() {
        T8104 bean = new T8104();
        return bean;
    }

    public static T8900_0900_time_up_command t8900_0900_time_up_command(Map<String, Object> map, Session session) {
        T8900_0900_time_up_command bean = new T8900_0900_time_up_command();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        bean.setDataLength(15);
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setSearchType(Integer.parseInt((String)dataMap.get("searchType")));
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime startTime = LocalDateTime.parse((CharSequence)dataMap.get("startDate"), df);
        LocalDateTime endTime = LocalDateTime.parse((CharSequence)dataMap.get("endDate"), df);
        bean.setStartTime(startTime);
        bean.setEndTime(endTime);
        bean.setSearchNum(Integer.parseInt((String)dataMap.get("searchNumber")));
        return bean;
    }

    public static T8900_0900_terminal_status t8900_0900_terminal_status(Map<String, Object> map, Session session) {
        T8900_0900_terminal_status bean = new T8900_0900_terminal_status();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setStatus(Integer.parseInt((String)dataMap.get("status")));
        bean.setMsgContent((String)dataMap.get("msgContent"));
        return bean;
    }

    public static T8900_0900_terminal_set t8900_0900_terminal_set(Map<String, Object> map, Session session) {
        T8900_0900_terminal_set bean = new T8900_0900_terminal_set();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        bean.setDataLength(15);
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setParamNo(Integer.valueOf(dataMap.get("paramNo")));
        bean.setPhotoTime(Integer.valueOf(dataMap.get("photoTime")));
        bean.setUpSet(Integer.valueOf(dataMap.get("upSet")));
        bean.setIsReadAdd(Integer.valueOf(dataMap.get("isReadAdd")));
        bean.setClassDelayTime(Integer.valueOf(dataMap.get("classDelayTime")));
        bean.setUpSet(Integer.valueOf(dataMap.get("upSet")));
        bean.setCoachDelayTime(Integer.valueOf(dataMap.get("coachDelayTime")));
        bean.setVerifyTime(Integer.valueOf(dataMap.get("verifyTime")));
        bean.setIsCoachAcross(Integer.valueOf(dataMap.get("isCoachAcross")));
        bean.setIsStudentAcross(Integer.valueOf(dataMap.get("isStudentAcross")));
        bean.setResponseTime(Integer.valueOf(dataMap.get("responseTime")));
        return bean;
    }

    public static T8900_0900_terminal_param_search t8900_0900_terminal_param_search(Map<String, Object> map, Session session) {
        T8900_0900_terminal_param_search bean = new T8900_0900_terminal_param_search();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        bean.setDataLength(0);
        return bean;
    }

    public static T8105 T8105(Map<String, Object> map) {
        T8105 bean = new T8105();
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setCommand(Integer.valueOf((String)dataMap.get("command")));
        bean.setParameter((String)dataMap.get("parameter"));
        return bean;
    }

    public static T8201 T8201(Map<String, Object> map) {
        T8201 bean = new T8201();
        return bean;
    }

    public static T8202 T8202(Map<String, Object> map) {
        T8202 bean = new T8202();
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setInterval(Integer.valueOf((String)dataMap.get("interval")));
        bean.setValidityPeriod(Integer.valueOf((String)dataMap.get("validityPeriod")));
        return bean;
    }

    public static T8900_0900_photo_command t8900_0900_photo_command(Map<String, Object> map, Session session) {
        T8900_0900_photo_command bean = new T8900_0900_photo_command();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        bean.setDataLength(3);
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setUpMode(Integer.valueOf((String)dataMap.get("uploadMode")));
        bean.setChannelNo(Integer.valueOf((String)dataMap.get("cameraNumber")));
        bean.setPhotoSize(Integer.valueOf(((String)dataMap.get("photoSize")).replaceAll("^0[x|X]", ""), 16));
        return bean;
    }

    public static T8900_0900_photo_search_command t8900_0900_photo_search_command(Map<String, Object> map, Session session) {
        T8900_0900_photo_search_command bean = new T8900_0900_photo_search_command();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        bean.setDataLength(13);
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setSearchType(Integer.valueOf((String)dataMap.get("searchMode")));
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime startTime = LocalDateTime.parse((CharSequence)dataMap.get("startDate"), df);
        LocalDateTime endTime = LocalDateTime.parse((CharSequence)dataMap.get("endDate"), df);
        bean.setStartTime(startTime);
        bean.setEndTime(endTime);
        return bean;
    }

    public static T8900_0900_photo_up_only t8900_0900_photo_up_only(Map<String, Object> map, Session session) {
        T8900_0900_photo_up_only bean = new T8900_0900_photo_up_only();
        bean.setPacketNo(session.nextPacketNo());
        bean.setTerminalNo((String)map.get("devNum"));
        bean.setDataLength(1);
        Map<String, String> dataMap = (Map)map.get("data");
        bean.setPhotoNum((String)dataMap.get("photoNum"));
        return bean;
    }
}

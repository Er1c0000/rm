package com.dtsp.monitor.socket.common.protocol.commons;

import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:39
 * @Version 1.0
 */

public class MessageId {
    private static final Map<String, String> messageId = new HashMap(81);

    public MessageId() {
    }

    public static String get(int id) {
        String msgId = "0x" + StringUtils.leftPad(Integer.toHexString(id), 4, "0");
        String name = messageId.get(msgId);
        return name != null ? name : msgId;
    }

    static {
        messageId.put("0x0001", "终端通用应答");
        messageId.put("0x0002", "终端心跳");
        messageId.put("0x0003", "终端注销");
        messageId.put("0x0004", "查询服务器时间");
        messageId.put("0x0005", "终端补传分包请求");
        messageId.put("0x0100", "终端注册");
        messageId.put("0x0102", "终端鉴权");
        messageId.put("0x0104", "查询终端参数应答");
        messageId.put("0x0107", "查询终端属性应答");
        messageId.put("0x0108", "终端升级结果通知");
        messageId.put("0x0200", "位置信息汇报");
        messageId.put("0x0201", "位置信息查询应答");
        messageId.put("0x0301", "事件报告");
        messageId.put("0x0302", "提问应答");
        messageId.put("0x0303", "信息点播_取消");
        messageId.put("0x0500", "车辆控制应答");
        messageId.put("0x0608", "查询区域或线路数据应答");
        messageId.put("0x0700", "行驶记录数据上传");
        messageId.put("0x0701", "电子运单上报");
        messageId.put("0x0702", "驾驶员身份信息采集上报");
        messageId.put("0x0704", "定位数据批量上传");
        messageId.put("0x0705", "CAN总线数据上传");
        messageId.put("0x0800", "多媒体事件信息上传");
        messageId.put("0x0801", "多媒体数据上传");
        messageId.put("0x0802", "存储多媒体数据检索应答");
        messageId.put("0x0805", "摄像头立即拍摄命令应答");
        messageId.put("0x0900", "数据上行透传");
        messageId.put("0x8900", "数据下行透传");
        messageId.put("0x01f0", "平台登录请求");
        messageId.put("0x01f1", "平台登出请求");
        messageId.put("0x0900_0x0101", "上报教练员登录");
        messageId.put("0x8900_0x8101", "教练员登录应答");
        messageId.put("0x0900_0x0102", "上报教练员登出");
        messageId.put("0x8900_0x8102", "教练员登出应答");
        messageId.put("0x0900_0x0201", "上报学员登录");
        messageId.put("0x8900_0x8201", "学员登录应答");
        messageId.put("0x0900_0x0202", "上报学员登出");
        messageId.put("0x8900_0x8202", "学员登出应答");
        messageId.put("0x0900_0x0203", "上报学时记录");
        messageId.put("0x8900_0x8205", "命令上报学时记录");
        messageId.put("0x0900_0x0205", "命令上报学时记录应答");
        messageId.put("0x8900_0x8301", "立即拍照");
        messageId.put("0x0900_0x0301", "立即拍照应答");
        messageId.put("0x8900_0x8302", "查询照片");
        messageId.put("0x0900_0x0302", "查询照片应答");
        messageId.put("0x0900_0x0303", "上报照片查询结果");
        messageId.put("0x8900_0x8303", "上报照片查询结果应答");
        messageId.put("0x8900_0x8304", "上传指定照片");
        messageId.put("0x0900_0x0304", "上传指定照片应答");
        messageId.put("0x0900_0x0305", "照片上传初始化");
        messageId.put("0x8900_0x8305", "照片上传初始化应答");
        messageId.put("0x0900_0x0306", "照片上传数据包");
        messageId.put("0x8900_0x8501", "设置计时终端应用参数");
        messageId.put("0x0900_0x0501", "设置计时终端应用参数应答");
        messageId.put("0x8900_0x8502", "设置禁训状态");
        messageId.put("0x0900_0x0502", "设置禁训状态应答");
        messageId.put("0x8900_0x8503", "查询计时终端应用参数");
        messageId.put("0x0900_0x0503", "查询计时终端应用参数应答");
        messageId.put("0x0901", "数据压缩上报");
        messageId.put("0x0A00", "终端RSA公钥");
        messageId.put("0x0F00 - 0x0FFF", "终端上行消息保留");
        messageId.put("0x8001", "平台通用应答");
        messageId.put("0x8003", "服务器补传分包请求");
        messageId.put("0x8004", "查询服务器时间应答");
        messageId.put("0x8100", "终端注册应答");
        messageId.put("0x8103", "设置终端参数");
        messageId.put("0x8104", "查询终端参数");
        messageId.put("0x8105", "终端控制");
        messageId.put("0x8106", "查询指定终端参数");
        messageId.put("0x8107", "查询终端属性");
        messageId.put("0x8108", "下发终端升级包");
        messageId.put("0x8201", "位置信息查询");
        messageId.put("0x8202", "临时位置跟踪控制");
        messageId.put("0x8203", "人工确认报警消息");
        messageId.put("0x8204", "服务器向终端发起链路检测请求");
        messageId.put("0x8300", "文本信息下发");
        messageId.put("0x8301", "事件设置");
        messageId.put("0x8302", "提问下发");
        messageId.put("0x8303", "信息点播菜单设置");
        messageId.put("0x8304", "信息服务");
        messageId.put("0x8400", "电话回拨");
        messageId.put("0x8401", "设置电话本");
        messageId.put("0x8500", "车辆控制");
        messageId.put("0x8600", "设置圆形区域");
        messageId.put("0x8601", "删除圆形区域");
        messageId.put("0x8602", "设置矩形区域");
        messageId.put("0x8603", "删除矩形区域");
        messageId.put("0x8604", "设置多边形区域");
        messageId.put("0x8605", "删除多边形区域");
        messageId.put("0x8606", "设置路线");
        messageId.put("0x8607", "删除路线");
        messageId.put("0x8608", "查询区域或线路数据");
        messageId.put("0x8700", "行驶记录仪数据采集命令");
        messageId.put("0x8701", "行驶记录仪参数下传命令");
        messageId.put("0x8702", "上报驾驶员身份信息请求");
        messageId.put("0x8800", "多媒体数据上传应答");
        messageId.put("0x8801", "摄像头立即拍摄命令");
        messageId.put("0x8802", "存储多媒体数据检索");
        messageId.put("0x8803", "存储多媒体数据上传");
        messageId.put("0x8804", "录音开始命令");
        messageId.put("0x8805", "单条存储多媒体数据检索上传命令");
        messageId.put("0x8A00", "平台RSA公钥");
    }
}

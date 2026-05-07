package com.dtsp.monitor.socket.common.protocol.commons.transform;

import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:43
 * @Version 1.0
 */

@JsonFormat(
        shape = JsonFormat.Shape.OBJECT
)
public enum ParameterType {
    Ox0001(1, DataType.DWORD, "终端心跳发送间隔，单位为秒(s)"),
    Ox0002(2, DataType.DWORD, "TCP消息应答超时时间，单位为秒(s)"),
    Ox0003(3, DataType.DWORD, "TCP消息重传次数"),
    Ox0004(4, DataType.DWORD, "UDP消息应答超时时间，单位为秒(s)"),
    Ox0005(5, DataType.DWORD, "UDP消息重传次数"),
    Ox0006(6, DataType.DWORD, "SMS消息应答超时时间，单位为秒(s)"),
    Ox0007(7, DataType.DWORD, "SMS消息重传次数"),
    Ox0010(16, DataType.STRING, "主服务器APN，无线通信拨号访问点。若网络制式为CDMA，则该处为PPP拨号号码"),
    Ox0011(17, DataType.STRING, "主服务器无线通信拨号用户名"),
    Ox0012(18, DataType.STRING, "主服务器无线通信拨号密码"),
    Ox0013(19, DataType.STRING, "主服务器地址，IP或域名"),
    Ox0014(20, DataType.STRING, "备份服务器APN，无线通信拨号访问点"),
    Ox0015(21, DataType.STRING, "备份服务器无线通信拨号用户名"),
    Ox0016(22, DataType.STRING, "备份服务器无线通信拨号密码"),
    Ox0017(23, DataType.STRING, "备份服务器地址，IP或域名（2019版 以冒号分割主机和端口，多个服务器使用分号分隔）"),
    Ox0018(24, DataType.DWORD, "服务器TCP端口(2013版)"),
    Ox0019(25, DataType.DWORD, "服务器UDP端口(2013版)"),
    Ox0020(32, DataType.DWORD, "位置汇报策略，0：定时汇报；1：定距汇报；2：定时和定距汇报"),
    Ox0021(33, DataType.DWORD, "位置汇报方案，0：根据ACC状态；1：根据登录状态和ACC状态，先判断登录状态，若登录再根据ACC状态"),
    Ox0022(34, DataType.DWORD, "驾驶员未登录汇报时间间隔，单位为秒(s),>0"),
    Ox0027(39, DataType.DWORD, "休眠时汇报时间间隔，单位为秒(s),>0"),
    Ox0028(40, DataType.DWORD, "紧急报警时汇报时间间隔，单位为秒(s),>0"),
    Ox0029(41, DataType.DWORD, "缺省时间汇报间隔，单位为秒(s),>0"),
    Ox002C(44, DataType.DWORD, "缺省距离汇报间隔，单位为米(m),>0"),
    Ox002D(45, DataType.DWORD, "驾驶员未登录汇报距离间隔，单位为米(m),>0"),
    Ox002E(46, DataType.DWORD, "休眠时汇报距离间隔，单位为米(m),>0"),
    Ox002F(47, DataType.DWORD, "紧急报警时汇报距离间隔，单位为米(m),>0"),
    Ox0030(48, DataType.DWORD, "拐点补传角度，<180°"),
    Ox0040(64, DataType.STRING, "监控平台电话号码"),
    Ox0041(65, DataType.STRING, "复位电话号码，可采用此电话号码拨打终端电话让终端复位"),
    Ox0042(66, DataType.STRING, "恢复出厂设置电话号码，可采用此电话号码拨打终端电话让终端恢复出厂设置"),
    Ox0043(67, DataType.STRING, "监控平台SMS电话号码"),
    Ox0044(68, DataType.STRING, "接收终端SMS文本报警号码"),
    Ox0045(69, DataType.DWORD, "终端电话接听策略，0：自动接听；1：ACC ON时自动接听，OFF时手动接听"),
    Ox0046(70, DataType.DWORD, "每次最长通话时间，单位为秒(s),0为不允许通话，0xFFFFFFFF为不限制"),
    Ox0047(71, DataType.DWORD, "当月最长通话时间，单位为秒(s),0为不允许通话，0xFFFFFFFF为不限制"),
    Ox0048(72, DataType.STRING, "监听电话号码"),
    Ox0049(73, DataType.STRING, "监管平台特权短信号码"),
    Ox0050(80, DataType.DWORD, "报警屏蔽字。与位置信息汇报消息中的报警标志相对应，相应位为1则相应报警被屏蔽"),
    Ox0051(81, DataType.DWORD, "报警发送文本SMS开关，与位置信息汇报消息中的报警标志相对应，相应位为1则相应报警时发送文本SMS"),
    Ox0052(82, DataType.DWORD, "报警拍摄开关，与位置信息汇报消息中的报警标志相对应，相应位为1则相应报警时摄像头拍摄"),
    Ox0053(83, DataType.DWORD, "报警拍摄存储标志，与位置信息汇报消息中的报警标志相对应，相应位为1则对相应报警时牌的照片进行存储，否则实时长传"),
    Ox0054(84, DataType.DWORD, "关键标志，与位置信息汇报消息中的报警标志相对应，相应位为1则对相应报警为关键报警"),
    Ox0055(85, DataType.DWORD, "最高速度，单位为公里每小时(km/h)"),
    Ox0056(86, DataType.DWORD, "超速持续时间，单位为秒(s)"),
    Ox0057(87, DataType.DWORD, "连续驾驶时间门限，单位为秒(s)"),
    Ox0058(88, DataType.DWORD, "当天累计驾驶时间门限，单位为秒(s)"),
    Ox0059(89, DataType.DWORD, "最小休息时间，单位为秒(s)"),
    Ox005A(90, DataType.DWORD, "最长停车时间，单位为秒(s)"),
    Ox0070(112, DataType.DWORD, "图像/视频质量，1-10,1最好"),
    Ox0071(113, DataType.DWORD, "亮度，0-255"),
    Ox0072(114, DataType.DWORD, "对比度，0-127"),
    Ox0073(115, DataType.DWORD, "饱和度，0-127"),
    Ox0074(116, DataType.DWORD, "色度，0-255"),
    Ox0080(128, DataType.DWORD, "车辆里程表读数，1/10km"),
    Ox0081(129, DataType.WORD, "车辆所在的省域ID"),
    Ox0082(130, DataType.WORD, "车辆所在的市域ID"),
    Ox0083(131, DataType.STRING, "公安交通管理部门颁发的机动车号牌"),
    Ox0084(132, DataType.BYTE, "车牌颜色，按照JT/T415-2006的5.4.12"),
    Ox0085(133, DataType.DWORD, "车辆脉冲系数，车辆行驶1km距离过程中产生的脉冲信号个数");

    public int id;
    public DataType type;
    public String desc;

    private ParameterType(int id, DataType type, String desc) {
        this.id = id;
        this.type = type;
        this.desc = desc;
    }
}
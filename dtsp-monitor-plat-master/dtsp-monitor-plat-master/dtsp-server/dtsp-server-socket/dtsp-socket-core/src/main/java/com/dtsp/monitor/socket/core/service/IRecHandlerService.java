package com.dtsp.monitor.socket.core.service;


import com.dtsp.monitor.socket.core.entity.MessageData;

/**
* @ProjectName:
* @Description: TODO 处理接收到的指令接口
* @Author: mlx99
* @Date: 2022/8/17 12:02
* @version v1.0
*/
public interface IRecHandlerService {

    /***
     * @param termNo 设备编号
     * @param data      数据域
     * @return
     */
    MessageData actionHandler(String termNo, MessageData data);

    String cmd();

}

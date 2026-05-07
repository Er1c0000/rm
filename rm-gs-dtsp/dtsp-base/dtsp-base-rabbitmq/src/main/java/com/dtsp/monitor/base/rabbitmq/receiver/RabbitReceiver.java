package com.dtsp.monitor.base.rabbitmq.receiver;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.rabbitmq.config.RabbitMqConfig;
import com.dtsp.monitor.base.rabbitmq.enmus.MqProtocolType;
import com.dtsp.monitor.base.rabbitmq.protocol.MqProtocolData;
import com.dtsp.monitor.base.rabbitmq.service.MqCallBackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
* @Description: TODO	消息监听
* @Author: mlx99
* @Date: 2022/4/24 10:48
* @version v1.0
*/
@Slf4j
@Component
public class RabbitReceiver {


	
	/**
	 *	 接收队列消息
	 * @param data
	 */
	@RabbitListener(queues = RabbitMqConfig.QUEUE_EXP_SEND)
	public void receiverMsg(MqProtocolData data) {
		log.info(" 接收到队列消息：{}", JSONObject.toJSONString(data));
		try {
			if(data.getProtocolType() == MqProtocolType.CALLBACK){
				if(ObjectUtil.isNotEmpty(data.getCallBackService())) {
					MqCallBackService callBackService = SpringUtil.getBean(data.getCallBackService().getClass());
					boolean bo = callBackService.callBackHandler(data.getData());
					if(bo) {
						log.info("{}方法操作完成", data.getCallBackService().getClass().getName());
					}else{
						log.info("{}方法操作失败", data.getCallBackService().getClass().getName());
					}

					/*if(data.getCallBackService().newInstance() instanceof MqCallBackService) {
						MqCallBackService callBackService = (MqCallBackService) SpringUtil.getBean(data.getCallBackService());
						boolean bo = callBackService.callBackHandler(data.getData());
					}else{
						log.error("{}未实现回调接口[{}]的方法", data.getCallBackService().getName(), "MqCallBackService");
					}*/
				}else{
					log.info("未定义回调方法");
				}
			}else{
				log.info("无需回调处理");
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			log.info("操作失败：{}", e.toString());
		}
	}
	

}

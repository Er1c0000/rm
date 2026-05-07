package com.dtsp.monitor.base.rabbitmq.sender;

import com.dtsp.monitor.base.rabbitmq.config.RabbitMqConfig;
import com.dtsp.monitor.base.rabbitmq.protocol.MqProtocolData;
import com.dtsp.monitor.base.rabbitmq.service.ExpirationMessagePostProcessor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
* @Description: TODO	发送消息
* @Author: mlx99
* @Date: 2022/4/24 10:47
* @version v1.0
*/
@Slf4j
@Component
public class RabbitSender {
	private static Logger logger = LoggerFactory.getLogger(RabbitSender.class);
	@Autowired
	private RabbitTemplate rabbitTemplate;

	public void sendMsg(String client,Object msg) {
		log.info("Sender : 客户端--["+ client +"],消息--["+ msg +"]" );

		ExpirationMessagePostProcessor p=new ExpirationMessagePostProcessor(30*60*1000);
		
		this.rabbitTemplate.convertAndSend(client, msg,p);


	}

	/**
	 * 发送MQ消息
	 * @param data
	 */
	public void sendMsg(MqProtocolData data) {
		this.rabbitTemplate.convertAndSend(RabbitMqConfig.QUEUE_EXP_SEND, data);
	}
	
	/**
	 * 延时队列消息
	 * @param data	消息体
	 * @param t		延时时间，单位：毫秒
	 */
	public void sendExpMsg(MqProtocolData data, long t) {
		this.rabbitTemplate.convertAndSend(RabbitMqConfig.QUEUE_DELAY_PER_MESSAGE_TTL_EXP_SEND,
				data,
				message -> {
			// 设置延迟毫秒值
            message.getMessageProperties().setExpiration(String.valueOf(t));
            return message;
        });
		//this.rabbitTemplate.convertAndSend(MqConfig.QUEUE_DELAY_PER_MESSAGE_TTL_QRCODE_EXP_SEND, msg,new ExpirationMessagePostProcessor(t));
	}


	public void sendToClassRecordQueue(String request) {
		logger.info("[QUEUE] Send to ========> [ " + RabbitMqConfig.CLASS_RECORD_QUEUE + "]");
		if (TransactionSynchronizationManager.isSynchronizationActive()) {
			TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
				@Override
				public void afterCommit() {
					rabbitTemplate.convertAndSend(RabbitMqConfig.COMMON_TOPIC_EXCHANGE,
							RabbitMqConfig.CLASS_RECORD_QUEUE, request);
				}
			});
		} else {
			rabbitTemplate.convertAndSend(RabbitMqConfig.COMMON_TOPIC_EXCHANGE,
					RabbitMqConfig.CLASS_RECORD_QUEUE, request);
		}
		logger.info("[QUEUE] Finished");
	}

	public void sendToStagetrainningQueue(String request) {
		logger.info("[QUEUE] Send to ========> [ " + RabbitMqConfig.STAGE_TRAINNING_QUEUE + "]");
		if (TransactionSynchronizationManager.isSynchronizationActive()) {
			TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
				@Override
				public void afterCommit() {
					rabbitTemplate.convertAndSend(RabbitMqConfig.COMMON_TOPIC_EXCHANGE,
							RabbitMqConfig.STAGE_TRAINNING_QUEUE, request);
				}
			});
		} else {
			rabbitTemplate.convertAndSend(RabbitMqConfig.COMMON_TOPIC_EXCHANGE,
					RabbitMqConfig.STAGE_TRAINNING_QUEUE, request);
		}
		logger.info("[QUEUE] Finished");
	}

}

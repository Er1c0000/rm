package com.dtsp.monitor.base.rabbitmq.service;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;

/**
 * mq延时队列扩展类
 * @author mlx99
 *
 */
public class ExpirationMessagePostProcessor implements MessagePostProcessor {
	private long ttl = 0L;
	
	/**
	 * 设置延时时间
	 * @param ttl	单位：毫秒
	 */
	public ExpirationMessagePostProcessor(long ttl) {
		this.ttl = ttl;
	}
	
	
	@Override
	public Message postProcessMessage(Message message) throws AmqpException {
		message.getMessageProperties().setExpiration(Long.toString(ttl));
		//message.getMessageProperties().setDelay((int) ttl);
		return message;
	}

}

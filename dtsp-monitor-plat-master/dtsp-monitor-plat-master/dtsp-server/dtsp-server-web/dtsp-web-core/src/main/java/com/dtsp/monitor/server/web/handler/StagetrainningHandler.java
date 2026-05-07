package com.dtsp.monitor.server.web.handler;

import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.rabbitmq.config.RabbitMqConfig;
import com.dtsp.monitor.data.system.pub.domain.DtTeachRecorddtl;
import com.dtsp.monitor.data.system.pub.domain.DtTeachSubject;
import com.dtsp.monitor.data.system.pub.service.IDtTeachRecorddtlService;
import com.dtsp.monitor.data.system.pub.service.IDtTeachSubjectService;
import com.rabbitmq.client.Channel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

/**
 * @Author tangziya
 * @Date: 2024-07-16
 * @Description: 系统判断电子日志有效性
 */
@Service
public class StagetrainningHandler {
    private static final Logger logger = LoggerFactory.getLogger(StagetrainningHandler.class);
    @Autowired
    private IDtTeachSubjectService teachRecorddtlService;

    @RabbitListener(queues = RabbitMqConfig.STAGE_TRAINNING_QUEUE)
    public void execute(@Payload String request, @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag, Channel channel) {
        logger.info("阶段日志处理queues={}，接收消息request={}", RabbitMqConfig.CLASS_RECORD_QUEUE, request);
        DtTeachSubject subject = JSONObject.parseObject(request, DtTeachSubject.class);
        try {
            teachRecorddtlService.executeTeachSubject(subject);
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            logger.error("普通决策申请,手动ack失败, ", e);
        }
    }
}

package top.rangming.gs.dttrr.mq.handler;

import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import com.rabbitmq.client.Channel;
import top.rangming.gs.dttrr.dal.dataobject.DtTeachRecord;
import top.rangming.gs.dttrr.service.DtTeachRecorddtlService;

/**
 * 电子教学日志有效性判断处理器
 *
 * @Author [您的名字]
 * @Date: [当前日期]
 * @Description: 系统判断电子日志有效性
 */
@Service
public class TeachRecordValidityHandler {
    private static final Logger logger = LoggerFactory.getLogger(TeachRecordValidityHandler.class);

    @Autowired
    private DtTeachRecorddtlService dtTeachRecorddtlService;

    @RabbitListener(queues = "TEACH_RECORD_VALIDITY_QUEUE")
    public void execute(@Payload String request, @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag, Channel channel) {
        logger.info("电子日志有效性处理queues={}，接收消息request={}", "TEACH_RECORD_VALIDITY_QUEUE", request);

        try {
            // 解析消息
            DtTeachRecord record = JSONObject.parseObject(request, DtTeachRecord.class);

            // 处理电子教学日志有效性判断
            dtTeachRecorddtlService.checkValidity(record);

            // 确认消息处理成功
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            logger.error("电子日志有效性判断处理失败", e);
            try {
                // 处理失败，拒绝消息（可以根据业务需求决定是否重新入队）
                channel.basicNack(deliveryTag, false, false);
            } catch (Exception ex) {
                logger.error("消息拒绝失败", ex);
            }
        }
    }
}
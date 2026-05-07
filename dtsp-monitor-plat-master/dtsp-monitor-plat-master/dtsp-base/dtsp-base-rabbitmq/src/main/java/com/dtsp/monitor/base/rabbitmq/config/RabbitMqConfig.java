package com.dtsp.monitor.base.rabbitmq.config;


import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author mlx99
 * @Description:    队列配置
 */
@Configuration
public class RabbitMqConfig {
    public static final String MQ_PREFIX = "dtsp_monitoer_";

    public static final String EXCHANGE_PREFIX = "dtsp_monitoer.";
    /** 发送队列 */
    public static final String QUEUE_EXP_SEND = "dtsp::exp:send";

    /** 发送队列 DLX */
    public static final String DLX_EXP_SEND = "dtsp:exp:send:dlx";

    /** 发送队列 延迟缓冲（按消息） */
    public static final String QUEUE_DELAY_PER_MESSAGE_TTL_EXP_SEND = "dtsp:delay:per:message:exp:send";
    /**
     * 通用交换器名称
     */
    public static final String COMMON_TOPIC_EXCHANGE = EXCHANGE_PREFIX + "commonTopicExchange";

    /**
     * 电子教学日志队列
     */
    public static final String CLASS_RECORD_QUEUE = MQ_PREFIX + "class_record_queue";

    /**
     * 学员阶段队列
     */
    public static final String STAGE_TRAINNING_QUEUE = MQ_PREFIX + "stage_trainning_queue";
    /**
     * 创建通用交换器
     */
    @Bean
    public TopicExchange commonTopicExchange() {
        return new TopicExchange(COMMON_TOPIC_EXCHANGE);
    }
    /**
     * 风险初筛队列
     */
    @Bean
    public Queue classRecordQueue() {
        return new Queue(CLASS_RECORD_QUEUE, true);
    }
    /**
     * 风险初筛队列绑定
     */
    @Bean
    public Binding StagetrainningQueueBinding() {
        return BindingBuilder.bind(classRecordQueue()).to(commonTopicExchange())
                .with(STAGE_TRAINNING_QUEUE);
    }
    /**
     * 创建通用交换器
     */
    @Bean
    public Queue StagetrainningQueue() {
        return new Queue(STAGE_TRAINNING_QUEUE, true);
    }
    /**
     * 创建通用交换器
     */
    @Bean
    public Binding classRecordQueueBinding() {
        return BindingBuilder.bind(classRecordQueue()).to(commonTopicExchange())
                .with(CLASS_RECORD_QUEUE);
    }

    /**
     *	发送队列
     * @return
     */
    @Bean
    public Queue delayQueue() {
        return new Queue(QUEUE_EXP_SEND,true);
    }

    /**
     * 	发送队列
     * @return
     */
    @Bean
    public Queue delayQueueDelayPerMessageTTL() {
        return QueueBuilder.durable(QUEUE_DELAY_PER_MESSAGE_TTL_EXP_SEND)
                .withArgument("x-dead-letter-exchange", DLX_EXP_SEND)
                .withArgument("x-dead-letter-routing-key", QUEUE_EXP_SEND)
                .build();
    }

    @Bean
    public DirectExchange delayExchange(){
        return new DirectExchange(DLX_EXP_SEND);
    }

    @Bean
    public Binding delayBinding(Queue delayQueue, DirectExchange smsDelayExchange) {
        return BindingBuilder.bind(delayQueue)
                .to(smsDelayExchange)
                .with(QUEUE_EXP_SEND);
    }
}

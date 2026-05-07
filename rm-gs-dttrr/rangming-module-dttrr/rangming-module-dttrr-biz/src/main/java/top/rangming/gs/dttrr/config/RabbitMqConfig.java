package top.rangming.gs.dttrr.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ队列配置
 *
 * @Author [您的名字]
 * @Description: 电子教学日志队列配置
 */
@Configuration
public class RabbitMqConfig {
    public static final String MQ_PREFIX = "dttrr_";

    public static final String EXCHANGE_PREFIX = "dttrr.";

    /**
     * 通用交换器名称
     */
    public static final String COMMON_TOPIC_EXCHANGE = EXCHANGE_PREFIX + "commonTopicExchange";

    /**
     * 电子教学日志队列
     */
    public static final String TEACH_RECORD_QUEUE = MQ_PREFIX + "teach_record_queue";

    /**
     * 电子教学日志有效性队列
     */
    public static final String TEACH_RECORD_VALIDITY_QUEUE = MQ_PREFIX + "teach_record_validity_queue";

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
     * 电子教学日志队列
     */
    @Bean
    public Queue teachRecordQueue() {
        return new Queue(TEACH_RECORD_QUEUE, true);
    }

    /**
     * 电子教学日志有效性队列
     */
    @Bean
    public Queue teachRecordValidityQueue() {
        return new Queue(TEACH_RECORD_VALIDITY_QUEUE, true);
    }

    /**
     * 学员阶段队列
     */
    @Bean
    public Queue stageTrainningQueue() {
        return new Queue(STAGE_TRAINNING_QUEUE, true);
    }

    /**
     * 电子教学日志队列绑定
     */
    @Bean
    public Binding teachRecordQueueBinding() {
        return BindingBuilder.bind(teachRecordQueue()).to(commonTopicExchange())
                .with(TEACH_RECORD_QUEUE);
    }

    /**
     * 电子教学日志有效性队列绑定
     */
    @Bean
    public Binding teachRecordValidityQueueBinding() {
        return BindingBuilder.bind(teachRecordValidityQueue()).to(commonTopicExchange())
                .with(TEACH_RECORD_VALIDITY_QUEUE);
    }

    /**
     * 学员阶段队列绑定
     */
    @Bean
    public Binding stageTrainningQueueBinding() {
        return BindingBuilder.bind(stageTrainningQueue()).to(commonTopicExchange())
                .with(STAGE_TRAINNING_QUEUE);
    }
}
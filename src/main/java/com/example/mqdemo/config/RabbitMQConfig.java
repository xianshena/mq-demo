package com.example.mqdemo.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig{
    public static final String DIRECT_EXCHANGE="direct.exchage";
    public static final String DIRECT_QUEUE="direct.queue";
    public static final String DIRECT_KEY="direct.key";
    //
     //Fanout 模式常量
    public static final String FANOUT_EXCHANGE="fanout.exchange";
    public static final String FANOUT_QUEUE_A="fanout.queue.a";
    public static final String Fanout_queue_B="fanout.queue.b";
    //topic 模式常量
    public static final String TOPIC_EXCHANGE="topic.exchange";
    public static final String TOPIC_QUEUE="topic.queue";
    public static final String TOPIC_KEY="ORDER.#";
    //direct moshi
    @Bean
    public DirectExchange directExchange(){
        return new DirectExchange(DIRECT_EXCHANGE);
    }
    @Bean
    public Queue directQueue(){
        return QueueBuilder.durable(DIRECT_QUEUE).build();
    }
    @Bean
    public Binding directBinding()
    {
        return BindingBuilder.bind(directQueue())
                .to(directExchange())
                .with(DIRECT_KEY);
    }
    //FANOUT 模式
    @Bean
    public FanoutExchange fanoutExchange()
    {
        return new FanoutExchange(FANOUT_EXCHANGE);
    }
    @Bean
    public Queue fanoutQueueA()
    {
        return QueueBuilder.durable(FANOUT_QUEUE_A).build();
    }
    @Bean
    public Queue fanoutQueueB()
    {
        return QueueBuilder.durable(Fanout_queue_B).build();
    }
    @Bean
    public Binding fanoutBindingA(){
        return BindingBuilder.bind(fanoutQueueA()).to(fanoutExchange());
    }
    @Bean
    public Binding fanoutBindingB()
    {
        return BindingBuilder.bind(fanoutQueueB()).to(fanoutExchange());
    }
    //topic模式
    @Bean
    public TopicExchange topicExchange()
    {
        return new TopicExchange(TOPIC_EXCHANGE);
    }
    @Bean
    Queue topicQueue()
    {
        return QueueBuilder.durable(TOPIC_QUEUE).build();
    }
    @Bean
    public Binding topicBinding(){
        return BindingBuilder.bind(topicQueue())
                .to(topicExchange())
                .with(TOPIC_KEY);
    }



}
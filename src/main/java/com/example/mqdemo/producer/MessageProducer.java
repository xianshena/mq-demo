package com.example.mqdemo.producer;

import com.example.mqdemo.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class MessageProducer
{

    @Autowired
    private RabbitTemplate rabbitTemplate;
    public void sendDirectMessage(String message){
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.DIRECT_EXCHANGE,
                RabbitMQConfig.DIRECT_KEY,
                message
        );
        System.out.println("[Direct]发送消息："+message);
    }
    public void sendFanoutMessage(String message){
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.FANOUT_EXCHANGE,
                "",
                message
        );
        System.out.println("[FANOUT广播消息：]"+message);
    }
    public void sendTopicMessage(String routingKey,String message)
    {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.TOPIC_EXCHANGE,
                routingKey,
                message
        );
        System.out.println("[Topic]routingKey"+routingKey+"消息："+message);
    }
}

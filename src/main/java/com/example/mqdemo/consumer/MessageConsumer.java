package com.example.mqdemo.consumer;

import com.example.mqdemo.config.RabbitMQConfig;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import com.rabbitmq.client.Channel;

@Component
public class MessageConsumer{
    @RabbitListener(queues = RabbitMQConfig.DIRECT_QUEUE)
    public void receiveDirectMessage(Message message, Channel channel)throws IOException{
        String msg = new String(message.getBody());
        System.out.println("Direct消费者】收到消息"+msg);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }
    //fanout duilie
    @RabbitListener(queues = RabbitMQConfig.FANOUT_QUEUE_A)
    public void receiveFanoutA(Message message,Channel channel)throws IOException{
        String msg=new String(message.getBody());
        System.out.println("Fanout消费者a收到消息："+msg);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }
    //fanout b duijie
    @RabbitListener(queues = RabbitMQConfig.Fanout_queue_B)
    public void receiveFanoutB(Message message,Channel channel)throws IOException{
        String msg = new String(message.getBody());
        System.out.println("FANOUT消费者b 收到消息"+msg);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }
    //topic 队列
    @RabbitListener(queues = RabbitMQConfig.TOPIC_QUEUE)
    public void receiveTopic(Message message,Channel channel)throws IOException{
        String msg=new String(message.getBody());
        String routingKey=message.getMessageProperties().getReceivedRoutingKey();
        System.out.println("[TOPIC消费者routingkey="+routingKey+"消息："+msg);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);

    }

}
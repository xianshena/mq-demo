package com.example.mqdemo.controller;

import com.example.mqdemo.producer.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mq")
public class MessageController {
    @Autowired
    private MessageProducer producer;
    @GetMapping("/direct")
    public String sendDirect(@RequestParam String msg){
        producer.sendDirectMessage(msg);
        return "Direct 消息已发送：" +msg;
    }
    @GetMapping("/fanout")
    public String sendFanout(@RequestParam String msg)
    {
        producer.sendFanoutMessage(msg);
        return "Fanout 消息已经广播："+msg;
    }
    @GetMapping("/topic")
    public String sendTopic(@RequestParam String key,@RequestParam String msg)
    {
        producer.sendTopicMessage(key,msg);
        return "Topic 消息已发送 ["+key+"] + " +msg;
    }
}
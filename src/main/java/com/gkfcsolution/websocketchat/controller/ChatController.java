package com.gkfcsolution.websocketchat.controller;

import com.gkfcsolution.websocketchat.entity.ChatMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Created on 2025 at 12:13
 * File: null.java
 * Project: websocket-chat
 *
 * @author Frank GUEKENG
 * @date 06/11/2025
 * @time 12:13
 */
@Controller
@Slf4j
public class ChatController {

    @MessageMapping("/sendMessage") // /app/sendMessage
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message){
        return message;
    }

    @GetMapping("chat")
    public String chat(){
        return "chat";
    }
}

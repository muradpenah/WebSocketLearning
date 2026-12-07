package com.example.websocketlearning.controller;

import com.example.websocketlearning.model.ChatMessage;
import com.example.websocketlearning.service.UserTracker;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ChatMessageController {

    private final UserTracker userTracker;
    public ChatMessageController(UserTracker userTracker) {
        this.userTracker = userTracker;
    }

    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message) {
        return message;
    }

    @MessageMapping("/join")
    @SendTo("/topic/messages")
    public ChatMessage join (ChatMessage chatMessage){
        userTracker.addUser(chatMessage.getSender());

        return new ChatMessage(
                "Melumat ! " ,
                chatMessage.getSender() + "chata qoshuldu",
                userTracker.getOnlineCount() + " aktivdir !"
        );
    }

    @MessageMapping("/leave")
    @SendTo("/topic/messages")
    public ChatMessage leave(ChatMessage chatMessage){
        userTracker.removeUser(chatMessage.getSender());

        return new ChatMessage(
                "Melumat ! " ,
                chatMessage.getSender() + " istifadechi chatdan ayrildi .",
                userTracker.getOnlineCount() + " deaktivdir !"
        );
    }






}

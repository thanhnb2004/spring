package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.form.ChatMessageForm;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IMessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;

import java.security.Principal;


@Controller
@Slf4j
public class ChatRealTimeController {
    @Autowired
    private IMessageService ms;


    @MessageMapping("/chat/send")   // client gửi tới /app/chat/send
    public void sendFirstMessage (Principal principal, @Payload ChatMessageForm form) {
        log.info("nooooooooooooooooooo"+form.getContent());
        ms.sendMessage( principal.getName(),form);
        
    }

}

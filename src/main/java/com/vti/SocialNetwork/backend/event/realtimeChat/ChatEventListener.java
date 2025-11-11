package com.vti.SocialNetwork.backend.event.realtimeChat;

import com.vti.SocialNetwork.backend.dto.MessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class ChatEventListener {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @EventListener
    public void onFirstChatMessage(OnSendFirstMessageEvent event) {
        MessageDTO dto = event.getDto();
        messagingTemplate.convertAndSendToUser(event.getEmailOfSender(),"/queue/conversation.created", dto);
//        messagingTemplate.convertAndSendToUser(event.getEmailOfReceiver(),String.format("/queue/message/%d",dto.getConversationId()),dto);
    }

    @EventListener
    public void onSendChatMessage(OnSendMessageEvent event) {
        MessageDTO dto = event.getDto();
        messagingTemplate.convertAndSendToUser(event.getEmailOfReceiver(),String.format("/queue/message/%d",dto.getConversationId()),dto);
    }

}

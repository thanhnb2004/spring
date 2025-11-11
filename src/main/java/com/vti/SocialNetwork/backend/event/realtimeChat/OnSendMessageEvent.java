package com.vti.SocialNetwork.backend.event.realtimeChat;

import com.vti.SocialNetwork.backend.dto.MessageDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class OnSendMessageEvent extends ApplicationEvent {
    private MessageDTO dto;
    private String emailOfReceiver;

    public OnSendMessageEvent(Object source, String emailOfReceiver, MessageDTO dto) {
        super(source);
        this.emailOfReceiver = emailOfReceiver;
        this.dto = dto;
    }


}

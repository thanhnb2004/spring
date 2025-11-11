package com.vti.SocialNetwork.backend.event.realtimeChat;

import com.vti.SocialNetwork.backend.dto.MessageDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.time.Clock;

@Getter
@Setter
public class OnSendFirstMessageEvent extends ApplicationEvent {

    private MessageDTO dto;
    private String emailOfSender;

    public OnSendFirstMessageEvent(Object source, String emailOfSender, MessageDTO dto) {
        super(source);
        this.emailOfSender = emailOfSender;
        this.dto = dto;
    }
}

package com.vti.SocialNetwork.backend.event.friendRequest;

import com.vti.SocialNetwork.backend.dto.FriendRequestDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class OnSendFriendRequestEvent extends ApplicationEvent {
    private String email;
    private FriendRequestDTO dto;
    public OnSendFriendRequestEvent(Object source, String email, FriendRequestDTO dto) {
        super(source);
        this.email = email;
        this.dto = dto;
    }
}

package com.vti.SocialNetwork.backend.event.friendRequest;

import com.vti.SocialNetwork.backend.dto.UserDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
public class OnDeclineFriendRequestEvent extends ApplicationEvent {
    private Integer userId;
    private UserDTO dto;
    public OnDeclineFriendRequestEvent(Object source, Integer userId, UserDTO dto) {
        super(source);
        this.userId = userId;
        this.dto = dto;
    }
}

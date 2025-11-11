package com.vti.SocialNetwork.backend.mapper;

import com.vti.SocialNetwork.backend.dto.FriendDTO;
import com.vti.SocialNetwork.backend.entity.Friend;
import org.springframework.stereotype.Component;

@Component
public class FriendMapper {

    public FriendDTO toDTO (Friend friend){
        FriendDTO dto = new FriendDTO();
        dto.setId(friend.getId());
        dto.setFriendId(friend.getFriend().getId());
        dto.setFullname(friend.getFriend().getFirstName() + " " + friend.getFriend().getLastName());
        dto.setAvatar(friend.getFriend().getAvatar());
        return dto;
    }
}

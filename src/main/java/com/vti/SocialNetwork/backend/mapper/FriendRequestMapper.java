package com.vti.SocialNetwork.backend.mapper;

import com.vti.SocialNetwork.backend.dto.FriendRequestDTO;
import com.vti.SocialNetwork.backend.entity.FriendRequest;
import org.springframework.stereotype.Component;

@Component
public class FriendRequestMapper {
    public FriendRequestDTO toDTO(FriendRequest friend){
        FriendRequestDTO dto = new FriendRequestDTO();
        dto.setFriendRequestId(friend.getId());
        dto.setSenderId(friend.getSender().getId());
        dto.setReceiverId(friend.getReceiver().getId());
        dto.setFullname(friend.getSender().getFirstName()+" "+friend.getSender().getLastName());
        dto.setAvatar(friend.getSender().getAvatar());
        dto.setStatus(friend.getStatus().toString());
        dto.setCreatedAt(friend.getCreatedAt());
        return dto;
    }
}

package com.vti.SocialNetwork.backend.service.ServiceInterface;

import com.vti.SocialNetwork.backend.dto.FriendDTO;

import java.util.List;

public interface IFriendService {

    List<FriendDTO> getAllFriendsByEmail(String emailOfUser);
}

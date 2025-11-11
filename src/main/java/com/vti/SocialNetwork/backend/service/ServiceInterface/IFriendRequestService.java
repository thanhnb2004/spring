package com.vti.SocialNetwork.backend.service.ServiceInterface;

import com.vti.SocialNetwork.backend.dto.FriendRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IFriendRequestService {
    public void sendFriendRequest (String emailOfSender,Integer receiverId);
    public void acceptFriendRequest(Integer requestId);
    public void declineFriendRequest(Integer requestId);

    Page<FriendRequestDTO> getAllFriendRequestsByReceiverEmail(Pageable pageable, String emailOfSender);
}

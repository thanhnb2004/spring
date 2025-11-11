package com.vti.SocialNetwork.backend.service.ServiceIplm;


import com.vti.SocialNetwork.backend.common.Status;
import com.vti.SocialNetwork.backend.dto.FriendRequestDTO;
import com.vti.SocialNetwork.backend.dto.UserDTO;
import com.vti.SocialNetwork.backend.entity.*;
import com.vti.SocialNetwork.backend.event.friendRequest.OnAcceptFriendRequestEvent;
import com.vti.SocialNetwork.backend.event.friendRequest.OnDeclineFriendRequestEvent;
import com.vti.SocialNetwork.backend.event.friendRequest.OnSendFriendRequestEvent;
import com.vti.SocialNetwork.backend.mapper.FriendRequestMapper;
import com.vti.SocialNetwork.backend.mapper.UserMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IFriendRequestRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IFriendRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IFriendRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Service
@Transactional
public class FriendRequestServiceImpl implements IFriendRequestService {

    @Autowired
    private IUserInfoRespository uir;

    @Autowired
    private IFriendRequestRespository frr;

    @Autowired
    private IFriendRespository fr;

    @Autowired
    private UserMapper um;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Autowired
    private FriendRequestMapper frm;

    @Override
    public void sendFriendRequest(String emailOfSender,Integer receiverId) {
        UserInfo sender = uir.findByEmail(emailOfSender).orElseThrow();
        UserInfo receiver = uir.findById(receiverId).orElseThrow();
        FriendRequest fr = new FriendRequest();
        fr.setSender(sender);
        fr.setReceiver(receiver);
        FriendRequest friendRequest = frr.save(fr);
        FriendRequestDTO dto = frm.toDTO(friendRequest);
        eventPublisher.publishEvent(new OnSendFriendRequestEvent(this, receiver.getEmail(), dto));
    }

    @Override
    public void acceptFriendRequest(Integer requestId) {
        FriendRequest friendRequest = frr.findById(requestId).orElseThrow();
        friendRequest.setStatus(Status.ACCEPTED);
        friendRequest.setRespondedAt(LocalDateTime.now());
        UserDTO dto = um.toDTO(friendRequest.getReceiver());
        eventPublisher.publishEvent(new OnAcceptFriendRequestEvent(this, friendRequest.getSender().getId(), dto));
        Friend friend1 = new Friend();
        friend1.setUser(friendRequest.getSender());
        friend1.setFriend(friendRequest.getReceiver());
        Friend friend2 = new Friend();
        friend2.setFriend(friendRequest.getSender());
        friend2.setUser(friendRequest.getReceiver());
        fr.save(friend1);
        fr.save(friend2);
    }

    @Override
    public void declineFriendRequest(Integer requestId) {
        FriendRequest friendRequest = frr.findById(requestId).orElseThrow();
        friendRequest.setStatus(Status.REJECTED);
        frr.delete(friendRequest);
        UserInfo receiver = friendRequest.getReceiver();
        UserDTO dto = um.toDTO(receiver);
        eventPublisher.publishEvent( new OnDeclineFriendRequestEvent(this, friendRequest.getSender().getId(), dto));
        frr.delete(friendRequest);
    }

    @Override
    public Page<FriendRequestDTO> getAllFriendRequestsByReceiverEmail(Pageable pageable, String emailOfSender) {
        UserInfo user = uir.findByEmail(emailOfSender).orElseThrow();
        Page<FriendRequest> friendRequests = frr.findByReceiverIdAndStatusNot(pageable,user.getId(), Status.ACCEPTED);
        Page<FriendRequestDTO> dtos = friendRequests.map(new Function<FriendRequest, FriendRequestDTO>() {
            @Override
            public FriendRequestDTO apply(FriendRequest friendRequest) {
                return frm.toDTO(friendRequest);
            }
        });

        return dtos;
    }
}

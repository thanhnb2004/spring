package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.common.Status;
import com.vti.SocialNetwork.backend.entity.FriendRequest;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IFriendRequestRespository extends JpaRepository<FriendRequest,Integer> {
    Page<FriendRequest> findByReceiverIdAndStatusNot(Pageable pageable, Integer id, Status status);

}

package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface IFriendRespository extends JpaRepository<Friend, Integer> {
    List<Friend> findByUserId(Integer userId);
}

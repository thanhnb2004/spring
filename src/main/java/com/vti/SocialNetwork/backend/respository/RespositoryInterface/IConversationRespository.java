package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IConversationRespository extends JpaRepository<Conversation, Integer> {
}

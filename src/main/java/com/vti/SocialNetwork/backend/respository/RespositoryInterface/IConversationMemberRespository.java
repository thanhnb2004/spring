package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.entity.ConversationMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IConversationMemberRespository extends JpaRepository<ConversationMember,Integer> {
}

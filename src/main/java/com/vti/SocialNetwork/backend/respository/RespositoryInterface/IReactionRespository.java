package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.common.ReactionType;
import com.vti.SocialNetwork.backend.entity.Reaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IReactionRespository extends JpaRepository<Reaction,Integer> {
    List<Reaction> findByPostIdOrderByCreatedAtAsc(Integer postId);
    void deleteByUser_IdAndPost_Id(Integer userId, Integer postId);
}

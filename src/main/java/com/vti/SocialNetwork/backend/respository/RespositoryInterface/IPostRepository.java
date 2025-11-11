package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IPostRepository extends JpaRepository<Post,Integer> {
    List<Post> findAllByOrderByCreatedAtDesc();
}

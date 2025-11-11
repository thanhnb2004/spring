package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICommentRespository extends JpaRepository<Comment, Integer> {
    List<Comment> findByPostIdAndParentIsNullOrderByCreatedAtAsc(Integer postId);
    List<Comment> findByParentIdOrderByCreatedAtAsc(Integer parentId);
}

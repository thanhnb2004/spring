package com.vti.SocialNetwork.backend.mapper;

import com.vti.SocialNetwork.backend.dto.CommentDTO;
import com.vti.SocialNetwork.backend.entity.Comment;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.CommentForm;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.ICommentRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {
    @Autowired
    private IPostRepository pr;

    @Autowired
    private ICommentRespository cr;

    public Comment toEntity(UserInfo user, CommentForm form){
        Comment comment = new Comment();
        comment.setContent(form.getContent());
        comment.setPost(pr.findById(form.getPostId()).orElseThrow());
        comment.setUser(user);
        Integer parentId = form.getParentId();
        if (parentId != null) {
            comment.setParent(cr.findById(parentId).orElseThrow());
        }
        return comment;
    }

    public CommentDTO toDTO (Comment comment){
        CommentDTO dto = new CommentDTO();
        dto.setAuthorId(comment.getUser().getId());
        dto.setAuthorFullname(comment.getUser().getFirstName()+" "+comment.getUser().getLastName());
        dto.setImageUrl(comment.getUser().getAvatar());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}

package com.vti.SocialNetwork.backend.mapper;

import com.vti.SocialNetwork.backend.dto.PostDTO;
import com.vti.SocialNetwork.backend.entity.Post;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.CreatePostForm;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {
    public Post toEntity (UserInfo user, CreatePostForm form){
        Post post = new Post();
        post.setContent(form.getContent());
        post.setAuthor(user);
        return post;
    }

    public PostDTO toDTO(Post post){
        UserInfo author = post.getAuthor();
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setContent(post.getContent());
        dto.setImageUrl(post.getImageUrl());
        dto.setFullname(author.getFirstName() + " " + author.getLastName());
        dto.setCreatedAt(post.getCreatedAt());
        if (!post.getComments().isEmpty()) {
            dto.setCommentCount(post.getComments().size());
        }
        if (!post.getReactions().isEmpty()) {
            dto.setReactionCount(post.getReactions().size());
        }
        return dto;
    }
}

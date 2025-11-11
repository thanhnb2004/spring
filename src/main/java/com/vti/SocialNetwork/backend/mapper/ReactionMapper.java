package com.vti.SocialNetwork.backend.mapper;

import com.vti.SocialNetwork.backend.dto.ReactionDTO;
import com.vti.SocialNetwork.backend.entity.Reaction;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.ReactionPostForm;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReactionMapper {

    @Autowired
    private IPostRepository pr;

    public ReactionDTO toDTO (Reaction reaction){
        ReactionDTO dto = new ReactionDTO();
        dto.setAuthorId(reaction.getUser().getId());
        dto.setAuthorFullname(reaction.getUser().getFirstName()+" "+reaction.getUser().getLastName());
        dto.setImageUrl(reaction.getUser().getAvatar());
        dto.setType(reaction.getType().toString());
        return dto;
    }

    public Reaction toEntity (ReactionPostForm form, UserInfo user){
        Reaction reaction = new Reaction();
        reaction.setPost(pr.findById(form.getPostId()).orElseThrow());
        reaction.setType(form.getReactionType());
        reaction.setUser(user);
        return reaction;
    }
}

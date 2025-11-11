package com.vti.SocialNetwork.backend.service.ServiceInterface;

import com.vti.SocialNetwork.backend.dto.ReactionDTO;
import com.vti.SocialNetwork.backend.form.ReactionPostForm;

import java.util.List;

public interface IReactionService {
    List<ReactionDTO> getReactionsByPostId(Integer postId);
    void createReaction (String emailOfUser, ReactionPostForm form);

    void deleteReaction(String emailOfUser, Integer postId);
}

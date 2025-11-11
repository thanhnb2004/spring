package com.vti.SocialNetwork.backend.service.ServiceIplm;

import com.vti.SocialNetwork.backend.common.ReactionType;
import com.vti.SocialNetwork.backend.dto.ReactionDTO;
import com.vti.SocialNetwork.backend.entity.Reaction;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.ReactionPostForm;
import com.vti.SocialNetwork.backend.mapper.ReactionMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IReactionRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IReactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ReactionServiceIplm implements IReactionService {

    @Autowired
    private IReactionRespository rr;

    @Autowired
    private IUserInfoRespository uir;

    @Autowired
    private ReactionMapper rm;

    @Override
    public List<ReactionDTO> getReactionsByPostId(Integer postId) {
        List<Reaction> reactions = rr.findByPostIdOrderByCreatedAtAsc(postId);
        List<ReactionDTO> dtos = new ArrayList<>();
        for(Reaction i : reactions){
            dtos.add(rm.toDTO(i));
        }
        return dtos;
    }

    @Override
    public void createReaction(String emailOfUser, ReactionPostForm form) {
        UserInfo user = uir.findByEmail(emailOfUser).orElseThrow();
        Reaction reaction = rm.toEntity(form,user);
        rr.save(reaction);
    }

    @Override
    public void deleteReaction(String emailOfUser, Integer postId) {
        UserInfo user = uir.findByEmail(emailOfUser).orElseThrow();
        rr.deleteByUser_IdAndPost_Id(user.getId(), postId);
    }

}

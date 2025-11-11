package com.vti.SocialNetwork.backend.service.ServiceIplm;

import com.vti.SocialNetwork.backend.dto.CommentDTO;
import com.vti.SocialNetwork.backend.entity.Comment;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.CommentForm;
import com.vti.SocialNetwork.backend.mapper.CommentMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.ICommentRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.ICommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CommentServiceIplm implements ICommentService {

    @Autowired
    private ICommentRespository cr;

    @Autowired
    private CommentMapper cm;

    @Autowired
    private IUserInfoRespository uir;

    @Override
    public void createComment(String emailOfUser, CommentForm form) {
        UserInfo user = uir.findByEmail(emailOfUser).orElseThrow();
        Comment comment = cm.toEntity(user,form);
        cr.save(comment);
    }

    @Override
    public List<CommentDTO> getAllCommentsByPostId(Integer postId) {
        List<Comment> comments = cr.findByPostIdAndParentIsNullOrderByCreatedAtAsc(postId);
        List<CommentDTO> dtos = new ArrayList<>();
        for(Comment i : comments){
            dtos.add(cm.toDTO(i));
        }
        return dtos;
    }

    @Override
    public List<CommentDTO> getAllCommnentsByParentId(Integer parentId) {
        List<Comment> comments = cr.findByParentIdOrderByCreatedAtAsc(parentId);
        List<CommentDTO> dtos = new ArrayList<>();
        for(Comment i : comments){
            dtos.add(cm.toDTO(i));
        }
        return dtos;
    }
}

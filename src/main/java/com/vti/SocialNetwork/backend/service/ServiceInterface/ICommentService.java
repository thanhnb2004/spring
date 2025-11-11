package com.vti.SocialNetwork.backend.service.ServiceInterface;

import com.vti.SocialNetwork.backend.dto.CommentDTO;
import com.vti.SocialNetwork.backend.form.CommentForm;

import java.util.List;

public interface ICommentService {
    void createComment (String emailOfUser, CommentForm form);
    List<CommentDTO> getAllCommentsByPostId(Integer postId);
    List<CommentDTO> getAllCommnentsByParentId(Integer parentId);
}

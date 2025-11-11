package com.vti.SocialNetwork.backend.service.ServiceInterface;

import com.vti.SocialNetwork.backend.dto.PostDTO;
import com.vti.SocialNetwork.backend.form.CreatePostForm;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface IPostService {
    public PostDTO createPost(String emailOfUser, CreatePostForm form, MultipartFile file) throws IOException;
    public List<PostDTO> getAllPosts();

    void deletePostById(Integer postId);
}

package com.vti.SocialNetwork.backend.service.ServiceIplm;

import com.vti.SocialNetwork.backend.dto.PostDTO;
import com.vti.SocialNetwork.backend.entity.Post;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.CreatePostForm;
import com.vti.SocialNetwork.backend.mapper.PostMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IPostRepository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IPostService;
import com.vti.SocialNetwork.backend.utils.FileManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class PostServiceIplm implements IPostService {

    @Autowired
    private IUserInfoRespository uir;

    @Autowired
    private PostMapper pm;

    @Autowired
    private IPostRepository pr;

    @Autowired
    private FileManager fm;

    @Override
    public PostDTO createPost(String emailOfUser, CreatePostForm form, MultipartFile file) throws IOException {
        String nameImage = "";
        if (file != null) {
            String linkFolder = "E:\\HTML-CSS\\SocialNetwork\\image";
            nameImage = UUID.randomUUID().toString()+"."+fm.getFormatFile(file.getOriginalFilename());
            String path = linkFolder + "\\" + nameImage;
            fm.createNewMultiPartFile(path,file);
        }

        UserInfo user = uir.findByEmail(emailOfUser).orElseThrow();
        Post post = pm.toEntity(user,form);
        post.setImageUrl("image/"+nameImage);
        PostDTO dto = pm.toDTO(post);
        pr.save(post);
        return dto;
    }

    @Override
    public List<PostDTO> getAllPosts() {
        List<Post> posts = pr.findAllByOrderByCreatedAtDesc();
        List<PostDTO> dtos = new ArrayList<>();
        for(Post i : posts){
            dtos.add(pm.toDTO(i));
        }
        return dtos;
    }

    @Override
    public void deletePostById(Integer postId) {
        pr.deleteById(postId);
    }
}

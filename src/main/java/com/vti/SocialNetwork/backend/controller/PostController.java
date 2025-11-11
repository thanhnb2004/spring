package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.dto.PostDTO;
import com.vti.SocialNetwork.backend.form.CreatePostForm;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(value = "api/v1/post")
@CrossOrigin("*")
public class PostController {

    @Autowired
    private IPostService ps;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createPost(Principal principal, @RequestPart("form") CreatePostForm form, @RequestPart(value = "file",required = false) MultipartFile file) throws IOException {
        PostDTO dto = ps.createPost(principal.getName(), form, file);
        return new ResponseEntity<PostDTO>(dto, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllPosts(){
        List<PostDTO> dtos = ps.getAllPosts();
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @DeleteMapping(params = "postId")
    public void deletePostById(@RequestParam Integer postId){
        ps.deletePostById(postId);
    }
}

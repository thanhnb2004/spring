package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.dto.CommentDTO;

import com.vti.SocialNetwork.backend.form.CommentForm;

import com.vti.SocialNetwork.backend.service.ServiceInterface.ICommentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(value = "api/v1/comment")
@CrossOrigin("*")
public class CommentController {

    @Autowired
    private ICommentService cs;

    @PostMapping
    public ResponseEntity<?> createComment(Principal principal, @RequestBody CommentForm form) {
        cs.createComment(principal.getName(), form);
        return new ResponseEntity<String>("Comment Success!", HttpStatus.OK);
    }

    @GetMapping(params = "postId")
    public ResponseEntity<?> getCommentsByPostId(@RequestParam Integer postId) {
        List<CommentDTO> dtos = cs.getAllCommentsByPostId(postId);
        return new ResponseEntity<>(dtos,HttpStatus.OK);
    }

    @GetMapping(params = "parentId")
    public ResponseEntity<?> getCommentsByParentId(@RequestParam Integer parentId) {
        List<CommentDTO> dtos = cs.getAllCommnentsByParentId(parentId);
        return new ResponseEntity<>(dtos,HttpStatus.OK);
    }
}

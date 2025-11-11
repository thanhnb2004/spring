package com.vti.SocialNetwork.backend.controller;


import com.vti.SocialNetwork.backend.dto.ReactionDTO;
import com.vti.SocialNetwork.backend.form.ReactionPostForm;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IReactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(value = "api/v1/reaction")
@CrossOrigin("*")
public class ReactionController {

    @Autowired
    private IReactionService rs;

    @PostMapping
    public ResponseEntity<?> createPost(Principal principal, @RequestBody ReactionPostForm form) {
        rs.createReaction(principal.getName(), form);
        return new ResponseEntity<String>("React Success!",HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getReactionByPostId(@RequestParam(value = "postId") Integer postId) {
        List<ReactionDTO> dtos = rs.getReactionsByPostId(postId);
        return new ResponseEntity<>(dtos,HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteReaction(Principal principal, @RequestParam(value = "postId") Integer postId) {
        rs.deleteReaction(principal.getName(), postId);
        return ResponseEntity.ok("Remove Success!");
    }

}

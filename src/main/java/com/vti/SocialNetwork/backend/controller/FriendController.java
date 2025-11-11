package com.vti.SocialNetwork.backend.controller;


import com.vti.SocialNetwork.backend.dto.FriendDTO;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IFriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(value = "api/v1/friends")
@CrossOrigin("*")
public class FriendController {

    @Autowired
    private IFriendService fr;

    @GetMapping
    public ResponseEntity<?>getAllFriendsByUserId(Principal principal){
        List<FriendDTO> dtos = fr.getAllFriendsByEmail(principal.getName());
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

}

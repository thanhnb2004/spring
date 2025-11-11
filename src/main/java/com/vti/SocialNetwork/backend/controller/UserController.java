package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.dto.PostDTO;
import com.vti.SocialNetwork.backend.dto.UserDTO;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IUserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(value = "api/v1/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private IUserInfoService uis;

    @GetMapping
    public ResponseEntity<?> getAllUserSuggestions(Principal principal){
        List<UserDTO> dtos = uis.getAllUserSuggestionsByEmailOfUser(principal.getName());
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }
}

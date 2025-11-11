package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.dto.UserDTO;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IUserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping(value = "api/v1/login")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private IUserInfoService uis;

    @Autowired
    private IUserRespository ur;

    @GetMapping
    public ResponseEntity<?> login(Principal principal){
        String email = principal.getName();
        UserDTO dto = uis.getUserByEmail(email);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

}

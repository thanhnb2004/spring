package com.vti.SocialNetwork.backend.controller;

import com.vti.SocialNetwork.backend.form.FormRegister;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IUserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "api/v1/register")
@CrossOrigin("*")
public class RegisterController {
    @Autowired
    private IUserInfoService uis;

    @PostMapping
    public ResponseEntity<?> registerNewUser(@RequestBody FormRegister form) {
        uis.registerNewUser(form);
        return new ResponseEntity<String>("We have sent 1 email. Please check email to active account!",
                HttpStatus.CREATED);
    }
}

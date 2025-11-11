package com.vti.SocialNetwork.backend.mapper;


import com.vti.SocialNetwork.backend.dto.UserDTO;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.FormRegister;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;



@Component
public class UserMapper {

    @Autowired
    private PasswordEncoder passwordEncoder;



    public UserDTO toDTO (UserInfo user){
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setAvatar(user.getAvatar());
        dto.setFullname(user.getFirstName() + " " + user.getLastName());
        dto.setGender(user.getGender().toString());
        dto.setDateOfBirth(user.getDateOfBirth());
        dto.setBio(user.getBio());
        dto.setCoverPhoto(user.getCoverPhoto());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
    public UserInfo toEntity (FormRegister form){

        UserInfo user = new UserInfo();
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());
        user.setDateOfBirth(form.getDateOfBirth());
        user.setGender(form.getGender());
        return user;
    }
}

package com.vti.SocialNetwork.backend.service.ServiceIplm;

import com.vti.SocialNetwork.backend.dto.UserDTO;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.FormRegister;
import com.vti.SocialNetwork.backend.mapper.UserMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IUserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceIplm implements IUserInfoService {
    @Autowired
    private IUserInfoRespository uir;

    @Autowired
    private UserMapper um;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserInfo user = uir.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user"));
        return new org.springframework.security.core.userdetails.User(user.getEmail(),user.getPassword(), AuthorityUtils.createAuthorityList("ROLE_USER"));
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        return um.toDTO(uir.findByEmail(email).orElseThrow(() ->
                new UsernameNotFoundException("Không tìm thấy user với email: " + email)));
    }

    @Override
    @Transactional
    public void registerNewUser(FormRegister form) {
        UserInfo userInfo = um.toEntity(form);

        uir.save(userInfo);
    }

    @Override
    public List<UserDTO> getAllUserSuggestionsByEmailOfUser(String emailOfUser) {
        List<UserInfo> users = uir.findFriendSuggestions(uir.findByEmail(emailOfUser).orElseThrow().getId());
        List<UserDTO> dtos = new ArrayList<>();
        for (UserInfo i : users){
            dtos.add(um.toDTO(i));
        }
        return dtos;
    }
}

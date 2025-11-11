package com.vti.SocialNetwork.backend.service.ServiceInterface;


import com.vti.SocialNetwork.backend.dto.UserDTO;
import com.vti.SocialNetwork.backend.form.FormRegister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface IUserInfoService extends UserDetailsService {
    public UserDTO getUserByEmail (String email);
    public void registerNewUser (FormRegister form);
    List<UserDTO> getAllUserSuggestionsByEmailOfUser(String emailOfUser);

}

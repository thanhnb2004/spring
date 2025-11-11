package com.vti.SocialNetwork.backend.service.ServiceIplm;

import com.vti.SocialNetwork.backend.dto.FriendDTO;
import com.vti.SocialNetwork.backend.entity.Friend;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.mapper.FriendMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IFriendRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IFriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class FriendServiceIplm implements IFriendService {

    @Autowired
    private IFriendRespository fr;

    @Autowired
    private IUserInfoRespository uir;

    @Autowired
    private FriendMapper fm;

    @Override
    public List<FriendDTO> getAllFriendsByEmail(String emailOfUser) {
        UserInfo user = uir.findByEmail(emailOfUser).orElseThrow();
        List<Friend> friends = fr.findByUserId(user.getId());
        List<FriendDTO> dtos = new ArrayList<>();
        for(Friend i : friends){
            dtos.add(fm.toDTO(i));
        }
        return dtos;
    }
}

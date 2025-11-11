package com.vti.SocialNetwork;

import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IUserInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class SocialNetworkApplicationTests {

	@Autowired
	private IUserInfoRespository uir;

	@Autowired
	private PasswordEncoder passwordEncoder;
	@Test
	void contextLoads() {
		UserInfo user = uir.findByEmail("fsgy231231qw").orElse(null);
		System.out.println(passwordEncoder.matches("123456",user.getPassword()));
	}

}

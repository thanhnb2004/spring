package com.vti.SocialNetwork.backend.respository.RespositoryInterface;

import com.vti.SocialNetwork.backend.entity.User;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface IUserInfoRespository extends JpaRepository<UserInfo,Integer> {
    public Optional<UserInfo> findByEmail (String email);

    @Query("""
           SELECT u
           FROM   User u
           WHERE  u.id <> :userId
             AND  u.id NOT IN (
                     SELECT CASE
                              WHEN fr.sender.id = :userId THEN fr.receiver.id
                              ELSE fr.sender.id
                            END
                     FROM   FriendRequest fr
                     WHERE  fr.sender.id  = :userId
                        OR  fr.receiver.id = :userId
                   )
           """)
    List<UserInfo> findFriendSuggestions(Integer userId);
}

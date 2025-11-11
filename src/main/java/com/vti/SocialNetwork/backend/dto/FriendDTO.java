package com.vti.SocialNetwork.backend.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FriendDTO {
    private Integer id;
    private Integer friendId;
    private String fullname;
    private String avatar;
}

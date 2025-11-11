package com.vti.SocialNetwork.backend.dto;

import com.vti.SocialNetwork.backend.common.ReactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReactionDTO {
    private Integer authorId;
    private String authorFullname;
    private String imageUrl;
    private String type;
}

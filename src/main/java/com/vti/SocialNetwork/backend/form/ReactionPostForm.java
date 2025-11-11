package com.vti.SocialNetwork.backend.form;


import com.vti.SocialNetwork.backend.common.ReactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReactionPostForm {
    private Integer postId;
    private ReactionType reactionType;
}

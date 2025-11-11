package com.vti.SocialNetwork.backend.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentForm {
    private Integer postId;
    private String content;
    private Integer parentId;
}

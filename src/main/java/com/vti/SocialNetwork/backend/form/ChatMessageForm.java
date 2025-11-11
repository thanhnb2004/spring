package com.vti.SocialNetwork.backend.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessageForm {
    private Integer conversationId;
    private String content;
    private Integer receiverId;
}

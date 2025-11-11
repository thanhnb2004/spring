package com.vti.SocialNetwork.backend.service.ServiceInterface;

import com.vti.SocialNetwork.backend.form.ChatMessageForm;

public interface IMessageService {
    void sendMessage(String emailOfUser, ChatMessageForm form);
}

package com.vti.SocialNetwork.backend.mapper;

import com.vti.SocialNetwork.backend.dto.MessageDTO;
import com.vti.SocialNetwork.backend.entity.Message;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.form.ChatMessageForm;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IConversationRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MassageMapper {

    @Autowired
    private IMessageRepository mr;

    @Autowired
    private IConversationRespository cr;

    public Message toEntity (UserInfo user, ChatMessageForm form){
        Message message = new Message();
        message.setConversation(cr.findById(form.getConversationId()).orElseThrow());
        message.setSender(user);
        message.setContent(form.getContent());
        return message;
    }

    public MessageDTO toDTO (Message message){
        MessageDTO dto = new MessageDTO();
        dto.setConversationId(message.getConversation().getId());
        dto.setContent(message.getContent());
        dto.setCreatedAt(message.getCreatedAt());
        dto.setStatus(message.getStatus().toString());
        return  dto;
    }
}

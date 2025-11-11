package com.vti.SocialNetwork.backend.service.ServiceIplm;

import com.vti.SocialNetwork.backend.dto.MessageDTO;
import com.vti.SocialNetwork.backend.entity.Conversation;
import com.vti.SocialNetwork.backend.entity.ConversationMember;
import com.vti.SocialNetwork.backend.entity.UserInfo;
import com.vti.SocialNetwork.backend.event.realtimeChat.OnSendFirstMessageEvent;
import com.vti.SocialNetwork.backend.event.realtimeChat.OnSendMessageEvent;
import com.vti.SocialNetwork.backend.form.ChatMessageForm;
import com.vti.SocialNetwork.backend.mapper.MassageMapper;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IConversationMemberRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IConversationRespository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IMessageRepository;
import com.vti.SocialNetwork.backend.respository.RespositoryInterface.IUserInfoRespository;
import com.vti.SocialNetwork.backend.service.ServiceInterface.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MessageServiceIplm implements IMessageService {

    @Autowired
    private IUserInfoRespository uir;

    @Autowired
    private MassageMapper mm;

    @Autowired
    private IMessageRepository mr;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Autowired
    private IConversationRespository cr;

    @Autowired
    private IConversationMemberRespository cmr;

    @Override
    public void sendMessage(String emailOfUser, ChatMessageForm form) {

        UserInfo sender = uir.findByEmail(emailOfUser).orElseThrow();
        UserInfo receiver =  uir.findById(form.getReceiverId()).orElseThrow();
        MessageDTO dto = mm.toDTO(mm.toEntity(sender,form));

        if (form.getConversationId() == null) {
            Conversation conversation = cr.save(new Conversation());

            form.setConversationId(conversation.getId());

            ConversationMember member1 = new ConversationMember();
            member1.setConversation(conversation);
            member1.setUser(sender);
            cmr.save(member1);

            ConversationMember member2 = new ConversationMember();
            member2.setConversation(conversation);
            member2.setUser(receiver);
            cmr.save(member2);

            dto = mm.toDTO(mm.toEntity(sender,form));
            eventPublisher.publishEvent(new OnSendFirstMessageEvent(this,emailOfUser,dto));

        }
        eventPublisher.publishEvent(new OnSendMessageEvent(this, receiver.getEmail(), dto));
        mr.save(mm.toEntity(sender,form));
    }

}

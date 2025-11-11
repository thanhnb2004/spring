package com.vti.SocialNetwork.backend.event.friendRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class FriendRequestNotificationListener {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @EventListener
    public void handleSend(OnSendFriendRequestEvent event) {

        messagingTemplate.convertAndSendToUser(

                event.getEmail(),
                "/queue/notifications",
                event.getDto()
        );
    }

    @EventListener
    public void handleAccept(OnAcceptFriendRequestEvent event) {

        messagingTemplate.convertAndSendToUser(
                event.getUserId().toString(),
                "/queue/notifications",
                event.getDto()
        );
    }


    @EventListener
    public void handleDecline(OnDeclineFriendRequestEvent event) {
        messagingTemplate.convertAndSendToUser(
                event.getUserId().toString(),
                "/queue/notifications",
                event.getDto()
        );
    }
}

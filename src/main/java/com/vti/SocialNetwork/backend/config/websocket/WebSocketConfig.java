package com.vti.SocialNetwork.backend.config.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Autowired
    private AuthChannelInterceptor authChannelInterceptor;



    @Override
//     Đăng ký endpoint cho client connect WebSocket.
    public void registerStompEndpoints(StompEndpointRegistry registry) {
//        Khi client connect, nó sẽ dùng URL ws://localhost:8080/ws
        registry.addEndpoint("/ws")
//                 Cho phép mọi domain connect WebSocket (CORS).
                .setAllowedOriginPatterns("*")
//                Nếu trình duyệt client không hỗ trợ WebSocket, sẽ fallback sang SockJS
                .withSockJS();
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(authChannelInterceptor);
    }


    @Override
//    Cấu hình nơi broker gửi tin.
    public void configureMessageBroker(MessageBrokerRegistry registry) {
//        Bật SimpleBroker (bộ nhớ RAM) để xử lý tin
        registry.enableSimpleBroker("/topic", "/queue");
//        Những message gửi tới /app/** sẽ đi vào @MessageMapping controller.
        registry.setApplicationDestinationPrefixes("/app");
//        Dùng để gửi tin cá nhân hóa /user/{username}/queue/xxx.
        registry.setUserDestinationPrefix("/user");
    }
}

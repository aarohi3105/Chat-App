package com.aarohi.chat.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {


    @Override
    public void configureMessageBroker(MessageBrokerRegistry config){
        //server sends message through this route // /topic/message
       config.enableSimpleBroker("/topic");
       //all the messages sent by clients contain this /app in the url
        //server side controller method will be created which will handle the url having /app
       config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    //stomp endpoint subscribed the client
    public void registerStompEndpoints(StompEndpointRegistry registry){
        registry.addEndpoint("/chat").setAllowedOrigins("http://localhost:5173").withSockJS();

        // /chat endpoint par connection establish hoga frontend se backend par
    }

}

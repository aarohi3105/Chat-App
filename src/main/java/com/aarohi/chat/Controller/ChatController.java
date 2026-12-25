package com.aarohi.chat.Controller;


import com.aarohi.chat.Repository.RoomRepo;
import com.aarohi.chat.Service.ChatService;
import com.aarohi.chat.entities.Message;
import com.aarohi.chat.payload.MessageRequest;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/sendMessage/{roomId}")
    @SendTo("/topic/room/{roomId}") //broadcasts the message to everyone who has subscribed to topic
    public Message sendMessage(
            @DestinationVariable String roomId,
            @RequestBody MessageRequest request
    ) {
        return chatService.saveMessage(roomId, request);
    }
}

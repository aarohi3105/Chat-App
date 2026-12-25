package com.aarohi.chat.Service;

import com.aarohi.chat.Repository.RoomRepo;
import com.aarohi.chat.entities.Message;
import com.aarohi.chat.entities.Room;
import com.aarohi.chat.payload.MessageRequest;

import java.time.LocalDateTime;

public class ChatService {

    private final RoomRepo roomRepository;

    public ChatService(RoomRepo roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Message saveMessage(String roomId, MessageRequest request) {
        Room room = roomRepository.findByRoomId(request.getRoomId());
        if (room == null) {
            throw new IllegalArgumentException("Room not found!!");
        }

        Message message = new Message();
        message.setContent(request.getContent());
        message.setSender(request.getSender());
        message.setTimeStamp(LocalDateTime.now());

        room.getMessages().add(message);
        roomRepository.save(room);

        return message;
    }
}

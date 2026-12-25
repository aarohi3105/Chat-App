package com.aarohi.chat.Service;

import com.aarohi.chat.Repository.RoomRepo;
import com.aarohi.chat.entities.Message;
import com.aarohi.chat.entities.Room;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private final RoomRepo roomRepository;


    public RoomService(RoomRepo roomRepository){
        this.roomRepository=roomRepository;
    }

    public Room createRoom(String roomId){
        if(roomRepository.findByRoomId(roomId)!=null){
            throw new IllegalArgumentException("Room already exists with ID: "+ roomId);
        }
        Room room = new Room();
        room.setRoomId(roomId);
        return roomRepository.save(room);
    }

    public Room findRoomById(String roomId){
        Room room = roomRepository.findByRoomId(roomId);

        if(room==null){
            throw new IllegalArgumentException("no such room exists");
        }
        return room;
    }

    public List<Message> getMessages(String roomId, int page , int size){
        // 1. Find the room
        Room room = roomRepository.findByRoomId(roomId);
        if (room == null) {
            throw new IllegalArgumentException("Room not found!!");
        }
        // 2. Get all messages from the room
        List<Message> messages = room.getMessages();
        // 3. Apply pagination (from latest messages backwards)
        int start = Math.max(0, messages.size() - (page + 1) * size);
        int end = Math.min(messages.size(), start + size);

        return messages.subList(start, end);
    }
}

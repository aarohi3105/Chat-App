package com.aarohi.chat.Repository;

import com.aarohi.chat.entities.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoomRepo extends MongoRepository<Room,String> {
    //get room using roomId
    Room findByRoomId(String roomId);
}

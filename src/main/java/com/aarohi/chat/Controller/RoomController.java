package com.aarohi.chat.Controller;

import com.aarohi.chat.Service.RoomService;
import com.aarohi.chat.entities.Message;
import com.aarohi.chat.entities.Room;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {
    private final RoomService roomService;
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
    //create a room
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String roomId){
        try{
            Room savedRoom = roomService.createRoom(roomId);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        }

        @GetMapping("/{roomId}")
    public ResponseEntity<?> joinRoom(@PathVariable String roomId){

        try{
            Room room = roomService.findRoomById(roomId);
            return ResponseEntity.ok(room);
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        }

        //fetching messages using the concept of pagination
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(@PathVariable String roomId,@RequestParam(value="page",defaultValue = "0",required = false) int page,
                                                     @RequestParam(value="size",defaultValue = "20" , required = false)int size){
    try{
        List<Message> paginatedMessages = roomService.getMessages(roomId,page,size);
        return ResponseEntity.ok(paginatedMessages);
    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().build();
    }

    }

    }


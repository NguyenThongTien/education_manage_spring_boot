package com.example.education_manage.service;


import com.example.education_manage.dto.request.CreateRoomRequest;
import com.example.education_manage.dto.request.UpdateRoomRequest;
import com.example.education_manage.dto.response.RoomResponse;
import com.example.education_manage.entity.Room;
import com.example.education_manage.entity.Subjects;
import com.example.education_manage.exceptions.AppExceptions;
import com.example.education_manage.exceptions.ErrorCode;
import com.example.education_manage.repository.RoomsRepository;
import lombok.AccessLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoomService {
    RoomsRepository roomsRepository;

    public RoomResponse createRoom(CreateRoomRequest createRoomRequest){
        Room room = Room.builder()
                .roomName(createRoomRequest.getRoomName())
                .capacity(createRoomRequest.getCapacity())
                .build();
        Room saveRoom = roomsRepository.save(room);
        return new RoomResponse(saveRoom.getId(), saveRoom.getRoomName(), saveRoom.getCapacity());
    }

    public RoomResponse updateRoom(UpdateRoomRequest updateRoomRequest){
        Room updateRoom = roomsRepository.findById(updateRoomRequest.getId())
                .orElseThrow(() -> new AppExceptions(ErrorCode.ROOM_EXISTED));

        updateRoom = Room.builder()
                .roomName(updateRoomRequest.getRoomName())
                .capacity(updateRoomRequest.getCapacity())
                .build();
        Room saveRoom = roomsRepository.save(updateRoom);
        return new RoomResponse(saveRoom.getId(), saveRoom.getRoomName(), saveRoom.getCapacity());
    }

    public void removeRoom(Long roomId){
        if (!roomsRepository.existsById(roomId)) {
            throw new AppExceptions(ErrorCode.ROOM_EXISTED);
        }
        roomsRepository.deleteById(roomId);
    }

    public List<Room> getRooms(){
        return roomsRepository.findAll();
    }
}

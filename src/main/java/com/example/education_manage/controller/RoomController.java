package com.example.education_manage.controller;

import com.example.education_manage.dto.request.CreateRoomRequest;
import com.example.education_manage.dto.request.CreateSubjectRequest;
import com.example.education_manage.dto.request.UpdateRoomRequest;
import com.example.education_manage.dto.response.RoomResponse;
import com.example.education_manage.dto.response.SubjectResponse;
import com.example.education_manage.entity.Room;
import com.example.education_manage.entity.Subjects;
import com.example.education_manage.helper.DataResponse;
import com.example.education_manage.service.RoomService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/room")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoomController {
    RoomService roomService;

    @PostMapping("/createRoom")
    @PreAuthorize("hasRole('ADMIN')")
    DataResponse<RoomResponse> createRoom(@RequestBody CreateRoomRequest createRoomRequest){
        var data = roomService.createRoom(createRoomRequest);
        return new DataResponse<>(1000,"success", "Tạo một phòng học thành công!", data);
    }

    @PutMapping("/updateRoom")
    @PreAuthorize("hasRole('ADMIN')")
    DataResponse<RoomResponse> updateRoom(@RequestBody UpdateRoomRequest updateRoomRequest){
        var data = roomService.updateRoom(updateRoomRequest);
        return new DataResponse<>(1000,"success", "cập nhật phòng học thành công!", data);
    }

    @DeleteMapping("/deleteRoom/{roomId}")
    DataResponse<RoomResponse> removeRoom(@PathVariable Long roomId){
        roomService.removeRoom(roomId);
        return new DataResponse<>(1000,"success", "Xóa phòng học thành công!", null);
    }

    @GetMapping("/getRooms")
    DataResponse<List<Room>> getRooms(){
        var data = roomService.getRooms();
        return new DataResponse<>(1000,"success", "Lấy danh phòng học thành công!", data);
    }
}

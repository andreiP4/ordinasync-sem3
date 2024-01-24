package OrdinaSync.MeetupApp.controller;


import OrdinaSync.MeetupApp.request.*;
import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.request.JoinCalenderItemRequest;
import OrdinaSync.MeetupApp.request.UpdateCalenderItemRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;
import OrdinaSync.MeetupApp.response.GetCalenderItemsResponse;
import OrdinaSync.MeetupApp.response.JoinCalenderItemResponse;
import OrdinaSync.MeetupApp.response.LeaveCalenderItemResponse;
import OrdinaSync.MeetupApp.response.UpdateCalenderItemResponse;
import OrdinaSync.MeetupApp.serviceimpl.ScheduleServiceImpl;
import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@AllArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {

    ScheduleServiceImpl scheduleService;

    @RolesAllowed({"USER", "ADMIN"})
    @PostMapping("/create")
    public ResponseEntity<CreateCalenderItemResponse> createSchedule( @RequestBody CreateCalenderItemRequest request){
        return ResponseEntity.ok().body(scheduleService.createScheduleItem(request));
    }

    @RolesAllowed({"USER","ADMIN"})
    @GetMapping("{username}")
    public ResponseEntity<GetCalenderItemsResponse> getUserSchedule( @PathVariable(value = "username") final String username, @RequestParam(value = "startTime") Date startTime, @RequestParam(value = "endTime") Date endTime ){
        try {
            GetCalenderItemsRequest request = new GetCalenderItemsRequest(startTime, endTime);
            return ResponseEntity.ok().body(scheduleService.getUserScheduleItems(username, request));
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }

    @RolesAllowed({"USER", "ADMIN"})
    @GetMapping()
    public ResponseEntity<GetCalenderItemsResponse> getOwnSchedule(@RequestParam(name = "startTime")Date startTime, @RequestParam(name = "endTime") Date endTime ) {
        System.out.println("hello");
        GetCalenderItemsRequest request = new GetCalenderItemsRequest(startTime, endTime);
        return ResponseEntity.ok().body(scheduleService.getOwnScheduleItems(request));
    }

    @RolesAllowed({"USER"})
    @PutMapping("/update")
    public  ResponseEntity<UpdateCalenderItemResponse> updateSchedule(@RequestBody UpdateCalenderItemRequest request){
        return ResponseEntity.ok().body(scheduleService.updateScheduleItem(request));
    }

    @RolesAllowed({"USER"})
    @PostMapping("/join")
    public ResponseEntity<JoinCalenderItemResponse> joinCalenderItem(@RequestBody JoinCalenderItemRequest request){
        return ResponseEntity.ok().body(scheduleService.joinCalenderItem(request));

    }

    @RolesAllowed({"USER"})
    @DeleteMapping("/leave")
    public ResponseEntity<LeaveCalenderItemResponse> leaveCalenderItem(@RequestBody LeaveCalenderItemRequest request) {

        return ResponseEntity.ok().body(scheduleService.leaveCalenderItem(request));

    }
}

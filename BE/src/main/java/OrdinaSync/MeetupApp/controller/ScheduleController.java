package OrdinaSync.MeetupApp.controller;


import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.request.JoinCalenderItemRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;
import OrdinaSync.MeetupApp.response.GetCalenderItemsResponse;
import OrdinaSync.MeetupApp.request.UpdateCalenderItemRequest;
import OrdinaSync.MeetupApp.response.JoinCalenderItemResponse;
import OrdinaSync.MeetupApp.serviceimpl.ScheduleServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {

    ScheduleServiceImpl scheduleService;

    @PostMapping("/create")
    public ResponseEntity<CreateCalenderItemResponse> createSchedule( @RequestBody CreateCalenderItemRequest request){
        return ResponseEntity.ok().body(scheduleService.createScheduleItem(request));
    }

    @GetMapping("{userId}")
    public ResponseEntity<GetCalenderItemsResponse> getUserSchedule( @PathVariable(value = "userId") final long userId, @RequestParam(value = "startTime")LocalDateTime startTime, @RequestParam(value = "endTime") LocalDateTime endTime ){

        GetCalenderItemsRequest request = new GetCalenderItemsRequest(startTime, endTime);
        return ResponseEntity.ok().body(scheduleService.getUserScheduleItems(userId, request));
    }

    @GetMapping()
    public ResponseEntity<GetCalenderItemsResponse> getOwnSchedule(@RequestParam(name = "startTime")LocalDateTime startTime, @RequestParam(name = "endTime") LocalDateTime endTime ) {
        GetCalenderItemsRequest request = new GetCalenderItemsRequest(startTime, endTime);
        return ResponseEntity.ok().body(scheduleService.getOwnScheduleItems(request));
    }

    @PostMapping("/update")
    public  ResponseEntity updateSchedule(@RequestBody UpdateCalenderItemRequest request){
        System.out.println("Update schedule item");
        scheduleService.updateScheduleItem(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/join")
    public ResponseEntity<JoinCalenderItemResponse> joinCalenderItem(@RequestBody JoinCalenderItemRequest request){

        return ResponseEntity.ok().body(scheduleService.joinCalenderItem(request));

    }

}

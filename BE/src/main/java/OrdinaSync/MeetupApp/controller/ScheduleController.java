package OrdinaSync.MeetupApp.controller;


import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.serviceimpl.ScheduleServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@AllArgsConstructor
@Controller
@RequestMapping("/schedule")
public class ScheduleController {

    ScheduleServiceImpl scheduleService;

    @PostMapping("/create")
    public ResponseEntity createSchedule(@RequestBody CreateCalenderItemRequest request){
        scheduleService.createScheduleItem(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity getSchedule(@RequestBody GetCalenderItemsRequest request){

        return ResponseEntity.ok(scheduleService.getScheduleItems(request));
    }
}

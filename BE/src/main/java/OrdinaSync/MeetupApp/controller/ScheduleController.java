package OrdinaSync.MeetupApp.controller;


import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.UpdateCalenderItemRequest;
import OrdinaSync.MeetupApp.serviceimpl.ScheduleServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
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
        System.out.println("Create schedule item");
        scheduleService.createScheduleItem(request);
        return ResponseEntity.ok().build();

    }

    @PostMapping("/update")
    public  ResponseEntity updateSchedule(@RequestBody UpdateCalenderItemRequest request){
        System.out.println("Update schedule item");
        scheduleService.updateScheduleItem(request);
        return ResponseEntity.ok().build();
    }
}

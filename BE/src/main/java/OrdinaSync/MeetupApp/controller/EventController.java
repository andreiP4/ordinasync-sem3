package OrdinaSync.MeetupApp.controller;

import OrdinaSync.MeetupApp.request.CreateEventItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.request.GetEventItemsRequest;
import OrdinaSync.MeetupApp.response.CreateEventItemResponse;
import OrdinaSync.MeetupApp.response.GetEventItemsResponse;
import OrdinaSync.MeetupApp.service.EventService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;
import java.util.Date;

@Controller
@AllArgsConstructor
@RequestMapping("/events")
public class EventController {
    private final EventService eventService;

    @PostMapping("/create")
    public ResponseEntity<CreateEventItemResponse> createEventItem (@RequestBody CreateEventItemRequest request) throws AuthenticationException {
        return ResponseEntity.ok(eventService.createEvent(request));
    }

    @GetMapping
    public ResponseEntity<GetEventItemsResponse> getEventItems (@RequestParam(name = "startTime") Date startTime, @RequestParam(name = "endTime") Date endTime){
        GetEventItemsRequest request = new GetEventItemsRequest(startTime, endTime);
        return ResponseEntity.ok().body(eventService.getEvents(request));
    }
}

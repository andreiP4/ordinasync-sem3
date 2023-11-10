package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;

public interface ScheduleService {
    CreateCalenderItemResponse createScheduleItem(CreateCalenderItemRequest request);
}

package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.UpdateCalenderItemRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;
import OrdinaSync.MeetupApp.response.UpdateCalenderItemResponse;

public interface ScheduleService {
    CreateCalenderItemResponse createScheduleItem(CreateCalenderItemRequest request);
    UpdateCalenderItemResponse updateScheduleItem(UpdateCalenderItemRequest request);
}

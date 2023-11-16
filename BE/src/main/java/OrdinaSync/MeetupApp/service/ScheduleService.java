package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;
import OrdinaSync.MeetupApp.response.GetCalenderItemsResponse;

public interface ScheduleService {
    CreateCalenderItemResponse createScheduleItem(CreateCalenderItemRequest request);

    GetCalenderItemsResponse getScheduleItems(GetCalenderItemsRequest request);
}

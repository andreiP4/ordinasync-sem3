package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.JoinCalenderItemRequest;
import OrdinaSync.MeetupApp.request.UpdateCalenderItemRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;
import OrdinaSync.MeetupApp.response.JoinCalenderItemResponse;
import OrdinaSync.MeetupApp.response.UpdateCalenderItemResponse;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.response.GetCalenderItemsResponse;

public interface ScheduleService {
    CreateCalenderItemResponse createScheduleItem(CreateCalenderItemRequest request);
    UpdateCalenderItemResponse updateScheduleItem(UpdateCalenderItemRequest request);
    GetCalenderItemsResponse getOwnScheduleItems(GetCalenderItemsRequest request);
    GetCalenderItemsResponse getUserScheduleItems(String username, GetCalenderItemsRequest request);

    JoinCalenderItemResponse joinCalenderItem(JoinCalenderItemRequest request);
}
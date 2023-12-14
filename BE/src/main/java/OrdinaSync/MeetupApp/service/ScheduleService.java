package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.*;
import OrdinaSync.MeetupApp.response.*;

public interface ScheduleService {
    CreateCalenderItemResponse createScheduleItem(CreateCalenderItemRequest request);
    UpdateCalenderItemResponse updateScheduleItem(UpdateCalenderItemRequest request);
    GetCalenderItemsResponse getOwnScheduleItems(GetCalenderItemsRequest request);
    GetCalenderItemsResponse getUserScheduleItems(long userId, GetCalenderItemsRequest request);

    JoinCalenderItemResponse joinCalenderItem(JoinCalenderItemRequest request);

    LeaveCalenderItemResponse leaveCalenderItem(LeaveCalenderItemRequest request);
}
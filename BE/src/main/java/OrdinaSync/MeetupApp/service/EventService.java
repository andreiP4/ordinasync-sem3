package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.CreateEventItemRequest;
import OrdinaSync.MeetupApp.request.GetEventItemsRequest;
import OrdinaSync.MeetupApp.response.CreateEventItemResponse;
import OrdinaSync.MeetupApp.response.GetEventItemsResponse;

public interface EventService {
    CreateEventItemResponse createEvent (CreateEventItemRequest request);
    GetEventItemsResponse getEvents (GetEventItemsRequest request);
}

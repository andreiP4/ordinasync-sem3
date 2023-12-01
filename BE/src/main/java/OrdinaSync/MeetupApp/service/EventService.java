package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.CreateEventItemRequest;
import OrdinaSync.MeetupApp.request.GetEventItemsRequest;
import OrdinaSync.MeetupApp.response.CreateEventItemResponse;
import OrdinaSync.MeetupApp.response.GetEventItemsResponse;

import javax.naming.AuthenticationException;

public interface EventService {
    CreateEventItemResponse createEvent (CreateEventItemRequest request) throws AuthenticationException;
    GetEventItemsResponse getEvents (GetEventItemsRequest request);
}

package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.EventItem;
import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.EventItemRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateEventItemRequest;
import OrdinaSync.MeetupApp.request.GetEventItemsRequest;
import OrdinaSync.MeetupApp.response.CreateEventItemResponse;
import OrdinaSync.MeetupApp.response.GetEventItemsResponse;
import OrdinaSync.MeetupApp.service.EventService;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import OrdinaSync.MeetupApp.serviceimpl.exception.DateException;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class EventServiceImpl implements EventService {

    private AccessToken requestAccessToken;

    private final EventItemRepository eventItemRepository;

    private final UserRepository userRepository;

    @Override
    public CreateEventItemResponse createEvent(CreateEventItemRequest request) throws AuthenticationException {
        //get the user
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        // Check if the user has the ADMIN role
        boolean isAdmin = userEntity.get().getUserRoles()
                .stream()
                .anyMatch(userRoleEntity -> userRoleEntity.getRole() == RoleEnum.ADMIN);
        if(!isAdmin){
            throw new AuthenticationException("USER_IS_NOT_ADMIN");
        }

        EventItem eventItem = EventItem.builder()
                .title(request.getTitle())
                .location(request.getLocation())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .ownerId(requestAccessToken.getUserId())
                .build();

        validateEventItem(eventItem);

        eventItemRepository.save(eventItem);

        return CreateEventItemResponse.builder()
                .message(eventItem.getStartTime() + " - " + eventItem.getEndTime() + ": " + eventItem.getTitle() + " ~ " + eventItem.getLocation())
                .build();
    }

    @Override
    public GetEventItemsResponse getEvents(GetEventItemsRequest request) {
        //make sure startdate isnt before enddate
        if (request.getStartTime().after(request.getEndTime())) {
            throw new DateException("START_DATE_AFTER_END_DATE");
        }
        if (request.getStartTime().compareTo(request.getEndTime()) == 0) {
            throw new DateException("START_DATE_EQUAL_TO_END_DATE");
        }

        List<EventItem> eventItems = eventItemRepository.getAllByStartTimeAfterAndEndTimeBefore(request.getStartTime(), request.getStartTime());

        return GetEventItemsResponse.builder()
                .eventItems(eventItems)
                .build();
    }

    private void validateEventItem(EventItem eventItem) {

        //check if start date is in future
        if (eventItem.getStartTime().before(Date.from(Instant.now()))) {
            throw new DateException("START_DATE_IN_PAST");
        }
        //check if start date/time is not after end date
        if (eventItem.getEndTime().before(eventItem.getStartTime())) {
            throw new DateException("START_DATE_AFTER_END_DATE");
        }
        if (eventItem.getEndTime().compareTo(eventItem.getStartTime()) == 0) {
            throw new DateException("START_DATE_EQUALS_END_DATE");
        }
        //check if title is not empty or null
        if (eventItem.getTitle() == null || eventItem.getTitle().isEmpty()) {
            throw new ArgumentLengthException("TITLE_IS_EMPTY");
        }
        if (eventItem.getTitle().length() > 100) {
            throw new ArgumentLengthException("TITLE_IS_TOO_LONG");
        }
        if (eventItem.getLocation() == null || eventItem.getLocation().isEmpty()) {
            throw new ArgumentLengthException("LOCATION_IS_EMPTY");
        }
        if (eventItem.getLocation().length() > 200) {
            throw new ArgumentLengthException("LOCATION_IS_TOO_LONG");
        }
    }
}

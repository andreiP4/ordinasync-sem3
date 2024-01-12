package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.EventItem;
import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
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
import java.time.LocalDate;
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
        //if(!isAdmin){
        //    throw new AuthenticationException("USER_IS_NOT_ADMIN");
        //}

        EventItem eventItem = EventItem.builder()
                .title(request.getTitle())
                .location(request.getLocation())
                .date(request.getDate())
                .time(request.getTimeslot())
                .ownerId(requestAccessToken.getUserId())
                .build();

        validateEventItem(eventItem);

        eventItemRepository.save(eventItem);

        return CreateEventItemResponse.builder()
                .message(eventItem.getDate() + " - " + eventItem.getTime() + ": " + eventItem.getTitle() + " ~ " + eventItem.getLocation())
                .build();
    }

    @Override
    public GetEventItemsResponse getEvents(GetEventItemsRequest request) {
        //make sure date is not before today
        if (request.getStart().after(request.getEnd())) {
            throw new DateException("START_DATE_AFTER_END_DATE");
        }
        if (request.getStart().compareTo(request.getEnd()) == 0) {
            throw new DateException("START_DATE_EQUAL_TO_END_DATE");
        }

        List<EventItem> eventItems = eventItemRepository.getAllByDateBetween(request.getStart(), request.getEnd());

        return GetEventItemsResponse.builder()
                .eventItems(eventItems)
                .build();
    }

    private void validateEventItem(EventItem eventItem) {
        //check if date is in the past
        if (eventItem.getDate().before(Date.from(Instant.now()))) {
            throw new DateException("DATE_IN_PAST");
        }
        //check if title is not empty or null
        if (eventItem.getTitle() == null || eventItem.getTitle().isEmpty()) {
            throw new ArgumentLengthException("TITLE_IS_EMPTY");
        }
        if (eventItem.getTitle().length() > 100) {
            throw new ArgumentLengthException("TITLE_IS_TOO_LONG");
        }
        if (eventItem.getLocation() == null) {
            throw new ArgumentLengthException("LOCATION_IS_EMPTY");
        }
        if (eventItem.getTime() == null) {
            throw new ArgumentLengthException("TIMESLOT_IS_EMPTY");
        }
    }
}

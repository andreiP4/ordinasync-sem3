package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.response.CreateCalenderItemResponse;
import OrdinaSync.MeetupApp.service.ScheduleService;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import OrdinaSync.MeetupApp.serviceimpl.exception.DateException;
import OrdinaSync.MeetupApp.serviceimpl.exception.UnauthorizedDataAccessException;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private AccessToken requestAccessToken;

    private final CalenderItemRepository calenderItemRepository;

    private final UserRepository userRepository;


    @Override
    public CreateCalenderItemResponse createScheduleItem(CreateCalenderItemRequest request) {
        //get the user
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        //make sure the user can only edit their own calendar
        if (requestAccessToken.getUserId() != userEntity.get().getId()) {
            throw new UnauthorizedDataAccessException("NOT_OWN_CALENDAR");
        }
        //validate the calenderItem
        CalenderItem calenderItem = CalenderItem.builder()
                .title(request.getTitle())
                .owner(userEntity.get())
                .location(request.getLocation())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        calenderItemValidator(calenderItem);

        //save the calenderItem
        calenderItemRepository.save(calenderItem);
        return null;
    }



    private void calenderItemValidator(CalenderItem calenderItem) {

        //check if start date is in future
        if (calenderItem.getStartTime().isBefore(java.time.LocalDateTime.now())) {
            throw new DateException("START_DATE_IN_PAST");
        }
        //check if start date/time is not after end date
        if (calenderItem.getEndTime().isBefore(calenderItem.getStartTime())) {
            throw new DateException("START_DATE_AFTER_END_DATE");
        }
        if (calenderItem.getEndTime().isEqual(calenderItem.getStartTime())) {
            throw new DateException("START_DATE_EQUALS_END_DATE");
        }
        //check if title is not empty or null
        if (calenderItem.getTitle() == null || calenderItem.getTitle().isEmpty()) {
            throw new ArgumentLengthException("TITLE_IS_EMPTY");
        }
        if (calenderItem.getTitle().length() > 100) {
            throw new ArgumentLengthException("TITLE_IS_TOO_LONG");
        }
        if (calenderItem.getLocation() == null || calenderItem.getLocation().isEmpty()) {
            throw new ArgumentLengthException("LOCATION_IS_EMPTY");
        }
        if (calenderItem.getLocation().length() > 200) {
            throw new ArgumentLengthException("LOCATION_IS_TOO_LONG");
        }
    }
}

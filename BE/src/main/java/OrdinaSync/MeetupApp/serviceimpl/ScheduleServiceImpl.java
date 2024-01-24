package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.entity.UserRoleEntity;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.*;
import OrdinaSync.MeetupApp.response.*;
import OrdinaSync.MeetupApp.service.ScheduleService;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import OrdinaSync.MeetupApp.serviceimpl.exception.CalenderException;
import OrdinaSync.MeetupApp.serviceimpl.exception.DateException;
import OrdinaSync.MeetupApp.serviceimpl.exception.UnauthorizedDataAccessException;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.time.Instant;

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
        if (!Objects.equals(requestAccessToken.getUserId(), userEntity.get().getId())) {
            throw new UnauthorizedDataAccessException("NOT_OWN_CALENDAR");
        }
        //validate the calenderItem
        CalenderItem calenderItem = new CalenderItem();
        if (requestAccessToken.hasRole("ADMIN")) {
            calenderItem = CalenderItem.builder()
                    .title(request.getTitle())
                    .ownerId(requestAccessToken.getUserId())
                    .attendees(null)
                    .location(request.getLocation())
                    .date(request.getDate())
                    .time(request.getTimeslot())
                    .isEvent(true)
                    .build();

        }
        else {
            calenderItem = CalenderItem.builder()
                    .title(request.getTitle())
                    .ownerId(requestAccessToken.getUserId())
                    .attendees(List.of(userEntity.get()))
                    .location(request.getLocation())
                    .date(request.getDate())
                    .time(request.getTimeslot())
                    .isEvent(false)
                    .build();

        }

        calenderItemValidator(calenderItem);

        //save the calenderItem
        calenderItemRepository.save(calenderItem);
        return CreateCalenderItemResponse.builder()
                .title(calenderItem.getTitle())
                .location(calenderItem.getLocation())
                .Date(calenderItem.getDate())
                .timeslot(calenderItem.getTime())
                .isEvent(calenderItem.isEvent())
                .build();
    }

    @Override
    public UpdateCalenderItemResponse updateScheduleItem(UpdateCalenderItemRequest request) {
        // Retrieve the user
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }

        // Retrieve the existing calendar item
        Optional<CalenderItem> existingItemOptional = calenderItemRepository.findById(request.getId());
        if (existingItemOptional.isEmpty()) {
            throw new EntityNotFoundException("CALENDAR_ITEM_NOT_FOUND");
        }

        CalenderItem existingItem = existingItemOptional.get();

        // Check if the user is the owner of the calendar item
        if (!existingItem.getOwnerId().equals(userEntity.get().getId())) {
            throw new UnauthorizedDataAccessException("NOT_OWN_CALENDAR");
        }

        // Update the calendar item fields
        existingItem.setLocation(request.getLocation());
        existingItem.setDate(request.getDate());
        existingItem.setTime(request.getTimeslot());

        // Validate the updated calendar item
        calenderItemValidator(existingItem);

        // Save the updated calendar item
        calenderItemRepository.save(existingItem);

        return UpdateCalenderItemResponse.builder().message("CALENDAR_ITEM_UPDATED").build();
    }

    @Override
    public GetCalenderItemsResponse getOwnScheduleItems(GetCalenderItemsRequest request) {
        //get the user
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }

        //make sure startdate isnt before enddate
        if (request.getStart().after(request.getEnd())) {
            throw new DateException("START_DATE_AFTER_END_DATE");
        }

        if (request.getStart().compareTo(request.getEnd()) == 0) {
            throw new DateException("START_DATE_EQUAL_TO_END_DATE");
        }


        //get the calenderItems

        System.out.println(request.getStart());
        System.out.println(request.getEnd());
        System.out.println(requestAccessToken.getUserId());
        List<CalenderItem> calenderItems = calenderItemRepository.getAllOwnCalendarItems(request.getStart(), request.getEnd(), requestAccessToken.getUserId());

        //build the response
        return GetCalenderItemsResponse.builder()
                .calenderItems(calenderItems)
                .build();
    }

    @Override
    public GetCalenderItemsResponse getUserScheduleItems(String username, GetCalenderItemsRequest request) {
        //get the user
        Optional<UserEntity> userEntity = Optional.of(userRepository.findByUsername(username));
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        if (userRepository.findAllAdmins().contains(userEntity.get())) {
            throw new UnauthorizedDataAccessException("ACCESS_FORBIDDEN");
        }

        //make sure startdate isnt before enddate
        if (request.getStart().after(request.getEnd())) {
            throw new DateException("START_DATE_AFTER_END_DATE");
        }
        if (request.getStart().compareTo(request.getEnd()) == 0) {
            throw new DateException("START_DATE_EQUAL_TO_END_DATE");
        }

        //get the calenderItems
        //TODO Change this to also pull items where im attending.
        List<CalenderItem> calenderItems = calenderItemRepository.getAllOwnCalendarItems(request.getStart(), request.getEnd(), userEntity.get().getId());

        //build the response
        return GetCalenderItemsResponse.builder()
                .calenderItems(calenderItems)
                .build();
    }

    @Override
    public JoinCalenderItemResponse joinCalenderItem(JoinCalenderItemRequest request) {

        //make sure the user that is being added is the user submitting the request
        if (requestAccessToken.getUserId() != request.getUserid()) {
            throw new UnauthorizedDataAccessException("NOT_OWN_CALENDAR");
        }
        //get the user
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }

        //get the calenderItem
        Optional<CalenderItem> calenderItem = calenderItemRepository.findById(request.getCalenderItemId());
        if (calenderItem.isEmpty()) {
            throw new EntityNotFoundException("CALENDAR_ITEM_NOT_FOUND");
        }

        //make sure the user is not already in the calenderItem
        if (calenderItem.get().getAttendees().contains(userEntity.get())) {
            throw new CalenderException("USER_ALREADY_IN_CALENDAR_ITEM");
        }

        //add the user to the calenderItem
        List<UserEntity> attendees = new ArrayList<>(calenderItem.get().getAttendees());
        attendees.add(userEntity.get());
        calenderItem.get().setAttendees(attendees);
        calenderItemRepository.save(calenderItem.get());

        return JoinCalenderItemResponse.builder()
                .message("JOINED")
                .build();
    }

    @Override
    public LeaveCalenderItemResponse leaveCalenderItem(LeaveCalenderItemRequest request) {

        //make sure the user that is being added is the user submitting the request
        if (requestAccessToken.getUserId() != request.getUserid()) {
            throw new UnauthorizedDataAccessException("NOT_OWN_CALENDAR");
        }
        //get the user
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }

        //get the calenderItem
        Optional<CalenderItem> calenderItem = calenderItemRepository.findById(request.getCalenderItemId());
        if (calenderItem.isEmpty()) {
            throw new EntityNotFoundException("CALENDAR_ITEM_NOT_FOUND");
        }

        //make sure the user is not already in the calenderItem
        if (!calenderItem.get().getAttendees().contains(userEntity.get())) {
            throw new CalenderException("USER_NOT_IN_CALENDAR_ITEM");
        }

        //add the user to the calenderItem
        List<UserEntity> attendees = new ArrayList<>(calenderItem.get().getAttendees());
        attendees.remove(userEntity.get());
        calenderItem.get().setAttendees(attendees);
        if (attendees.isEmpty()) {
            calenderItemRepository.delete(calenderItem.get());
            return LeaveCalenderItemResponse.builder()
                    .message("LEFT" + " " + "username: " + userEntity.get().getUsername() + " " + "CALENDAR_ITEM_DELETED")
                    .build();
        }
        calenderItemRepository.save(calenderItem.get());

        return LeaveCalenderItemResponse.builder()
                .message("LEFT" + " " + "username: " + userEntity.get().getUsername())
                .build();
    }

    private void calenderItemValidator(CalenderItem calenderItem) {

        //check if date is in the past
        if (calenderItem.getDate().before(Date.from(Instant.now()))) {
            throw new DateException("DATE_IN_PAST");
        }
        //check if title is not empty or null
        if (calenderItem.getTitle() == null || calenderItem.getTitle().isEmpty()) {
            throw new ArgumentLengthException("TITLE_IS_EMPTY");
        }
        if (calenderItem.getTitle().length() > 100) {
            throw new ArgumentLengthException("TITLE_IS_TOO_LONG");
        }
        if (calenderItem.getLocation() == null) {
            throw new ArgumentLengthException("LOCATION_IS_EMPTY");
        }
        if (calenderItem.getTime() == null) {
            throw new ArgumentLengthException("TIMESLOT_IS_EMPTY");
        }
    }
}

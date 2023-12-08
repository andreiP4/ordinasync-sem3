package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.request.JoinCalenderItemRequest;
import OrdinaSync.MeetupApp.response.GetCalenderItemsResponse;
import OrdinaSync.MeetupApp.response.JoinCalenderItemResponse;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import OrdinaSync.MeetupApp.serviceimpl.exception.CalenderException;
import OrdinaSync.MeetupApp.serviceimpl.exception.DateException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


class ScheduleServiceImplTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private CalenderItemRepository calenderItemRepository;

    private AutoCloseable autoCloseable;
    private ScheduleServiceImpl scheduleService;

    @Mock
    private AccessToken requestAccessToken;
    @BeforeEach
    void setup(){
        autoCloseable = MockitoAnnotations.openMocks(this);
        scheduleService = new ScheduleServiceImpl(requestAccessToken,calenderItemRepository,userRepository);
    }
    @AfterEach
    void tearDown() throws Exception{
        autoCloseable.close();
    }

    @Test
    public void createScheduleItemHappy() {
        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        request.setEndTime(Date.from(Instant.now().plus(35,ChronoUnit.MINUTES)));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);
        scheduleService.createScheduleItem(request);

        verify(calenderItemRepository).save(any()); //verify that the calenderItemRepository.save() method is called


    }

    @ParameterizedTest
    @ValueSource(strings = {"aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", ""})
    public void createScheduleItemTitleTooLongOrEmpty(String passedInValue) {

        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle(passedInValue);
        request.setLocation("location");
        request.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        request.setEndTime(Date.from(Instant.now().plus(35,ChronoUnit.MINUTES)));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        ArgumentLengthException exception = assertThrows(ArgumentLengthException.class, () -> scheduleService.createScheduleItem(request));
        //assert
        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        if (passedInValue.length() > 100) {
            assertEquals("TITLE_IS_TOO_LONG", exception.getReason());
        } else {
            assertEquals("TITLE_IS_EMPTY", exception.getReason());
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", ""})
    public void createScheduleItemLocationTooLongOrEmpty(String passedInValue) {

        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation(passedInValue);
        request.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        request.setEndTime(Date.from(Instant.now().plus(35,ChronoUnit.MINUTES)));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        ArgumentLengthException exception = assertThrows(ArgumentLengthException.class, () -> scheduleService.createScheduleItem(request));
        //assert
        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        if (passedInValue.length() > 200) {
            assertEquals("LOCATION_IS_TOO_LONG", exception.getReason());
        } else {
            assertEquals("LOCATION_IS_EMPTY", exception.getReason());
        }
    }

    @Test
    public void createScheduleItemStartDateInPast() {
        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(Date.from(Instant.now().minus(10, ChronoUnit.DAYS)));
        request.setEndTime(Date.from(Instant.now().minus(10, ChronoUnit.DAYS).plus(1, ChronoUnit.HOURS)));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        DateException exception = assertThrows(DateException.class, () -> scheduleService.createScheduleItem(request));

        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        assertEquals("START_DATE_IN_PAST", exception.getReason());

    }

    @Test
    public void createScheduleItemStartDateAfterEndDate() {
        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(Date.from(Instant.now().plus(2, ChronoUnit.HOURS)));
        request.setEndTime(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        DateException exception = assertThrows(DateException.class, () -> scheduleService.createScheduleItem(request));

        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        assertEquals("START_DATE_AFTER_END_DATE", exception.getReason());
    }

    @Test
    public void createScheduleItemStartDateEqualsEndDate() {

        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)));
        request.setEndTime(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        DateException exception = assertThrows(DateException.class, () -> scheduleService.createScheduleItem(request));

        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        assertEquals("START_DATE_EQUALS_END_DATE", exception.getReason());
    }


    @Test
    public void getScheduleItemsHappy() {

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(Date.from(Instant.now().plus(100, ChronoUnit.MINUTES)));
        calenderItem2.setEndTime(Date.from(Instant.now().plus(160, ChronoUnit.MINUTES)));
        calenderItem2.setOwnerId(1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));

        when(calenderItemRepository.getAllByStartTimeAfterAndEndTimeBeforeAndOwnerId(any(), any(), any())).thenReturn(java.util.List.of(calenderItem, calenderItem2));

        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setStartTime(Date.from(Instant.now().minus(1, ChronoUnit.DAYS)));
        request.setEndTime(Date.from(Instant.now().plus(1, ChronoUnit.DAYS)));
        GetCalenderItemsResponse response = scheduleService.getUserScheduleItems(1L, request);

        verify(calenderItemRepository, atMostOnce()).getAllByStartTimeAfterAndEndTimeBeforeAndOwnerId(any(), any(), any());

        //check if there are 2 items in the response list
        assertEquals(2, response.getCalenderItems().size());
    }

    @Test
    public void getScheduleItemsNonExistentUser() {

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(Date.from(Instant.now().plus(100, ChronoUnit.MINUTES)));
        calenderItem2.setEndTime(Date.from(Instant.now().plus(160, ChronoUnit.MINUTES)));
        calenderItem2.setOwnerId(1L);

        when(userRepository.findById(any())).thenReturn(java.util.Optional.empty());

        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setStartTime(Date.from(Instant.now().minus(1, ChronoUnit.DAYS)));
        request.setEndTime(Date.from(Instant.now().plus(1, ChronoUnit.DAYS)));



        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> scheduleService.getUserScheduleItems(1L, request));

        verify(calenderItemRepository, never()).getAllByStartTimeAfterAndEndTimeBeforeAndOwnerId(any(), any(), any());
        assertEquals("USER_NOT_FOUND", exception.getMessage());
    }



    @Test
    public void getScheduleItemsEndDateBeforeStartDate() {


        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(Date.from(Instant.now().plus(100, ChronoUnit.MINUTES)));
        calenderItem2.setEndTime(Date.from(Instant.now().plus(160, ChronoUnit.MINUTES)));
        calenderItem2.setOwnerId(1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));



        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setStartTime(Date.from(Instant.now().minus(1, ChronoUnit.DAYS)));
        request.setEndTime(Date.from(Instant.now().minus(2, ChronoUnit.DAYS)));

        DateException exception = assertThrows(DateException.class, () -> scheduleService.getUserScheduleItems(1L, request));

        verify(calenderItemRepository, never()).getAllByStartTimeAfterAndEndTimeBeforeAndOwnerId(any(), any(), any());
        assertEquals("START_DATE_AFTER_END_DATE", exception.getReason());
    }


    @Test
    public void getScheduleItemsEndDateEqualToStartDate() {


        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(Date.from(Instant.now().plus(100, ChronoUnit.MINUTES)));
        calenderItem2.setEndTime(Date.from(Instant.now().plus(160, ChronoUnit.MINUTES)));
        calenderItem2.setOwnerId(1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));



        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setStartTime(Date.from(Instant.now().minus(1, ChronoUnit.DAYS)));
        request.setEndTime(Date.from(Instant.now().minus(1, ChronoUnit.DAYS)));

        DateException exception = assertThrows(DateException.class, () -> scheduleService.getUserScheduleItems(1L, request));

        verify(calenderItemRepository, never()).getAllByStartTimeAfterAndEndTimeBeforeAndOwnerId(any(), any(), any());
        assertEquals("START_DATE_EQUAL_TO_END_DATE", exception.getReason());
    }


    @Test
    void JoinCalenderHappyFLow() {

        UserEntity user1 = new UserEntity();
        user1.setId(1L);
        user1.setUsername("admin");
        user1.setPassword("admin");
        user1.setUserRoles(null);

        UserEntity user2 = new UserEntity();
        user2.setId(2L);
        user2.setUsername("username");
        user2.setPassword("password");
        user2.setUserRoles(null);

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);
        calenderItem.setAttendees(List.of(user1));

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(2L)).thenReturn(Optional.of(user2));
        when(calenderItemRepository.findById(1L)).thenReturn(Optional.of(calenderItem));
        JoinCalenderItemRequest request = new JoinCalenderItemRequest(1L, 2L);

        JoinCalenderItemResponse response = scheduleService.joinCalenderItem(request);

        assertNotNull(response);
        assertEquals("JOINED", response.getMessage());
        assertTrue(calenderItem.getAttendees().contains(user2));
        verify(calenderItemRepository).save(calenderItem);
    }

    @Test
    void JoinCalenderUserNotFound() {

        UserEntity user1 = new UserEntity();
        user1.setId(1L);
        user1.setUsername("admin");
        user1.setPassword("admin");
        user1.setUserRoles(null);


        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);
        calenderItem.setAttendees(List.of(user1));

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(2L)).thenReturn(Optional.empty());
        when(calenderItemRepository.findById(1L)).thenReturn(Optional.of(calenderItem));
        JoinCalenderItemRequest request = new JoinCalenderItemRequest(1L, 2L);

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> scheduleService.joinCalenderItem(request));

        assertEquals("USER_NOT_FOUND", exception.getMessage());
        verify(calenderItemRepository, never()).save(calenderItem);
    }

    @Test
    void JoinCalenderCalenderItemNotFound() {


        UserEntity user2 = new UserEntity();
        user2.setId(2L);
        user2.setUsername("username");
        user2.setPassword("password");
        user2.setUserRoles(null);

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(2L)).thenReturn(Optional.of(user2));
        when(calenderItemRepository.findById(1L)).thenReturn(Optional.empty());
        JoinCalenderItemRequest request = new JoinCalenderItemRequest(1L, 2L);

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> scheduleService.joinCalenderItem(request));

        assertEquals("CALENDAR_ITEM_NOT_FOUND", exception.getMessage());
        verify(calenderItemRepository, never()).save(any());
    }

    @Test
    void JoinCalenderUserAlreadyInCalenderItem() {

        UserEntity user1 = new UserEntity();
        user1.setId(1L);
        user1.setUsername("admin");
        user1.setPassword("admin");
        user1.setUserRoles(null);

        UserEntity user2 = new UserEntity();
        user2.setId(2L);
        user2.setUsername("username");
        user2.setPassword("password");
        user2.setUserRoles(null);

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setEndTime(Date.from(Instant.now().plus(35, ChronoUnit.MINUTES)));
        calenderItem.setOwnerId(1L);
        calenderItem.setAttendees(List.of(user1, user2));

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(2L)).thenReturn(Optional.of(user2));
        when(calenderItemRepository.findById(1L)).thenReturn(Optional.of(calenderItem));
        JoinCalenderItemRequest request = new JoinCalenderItemRequest(1L, 2L);

        CalenderException exception = assertThrows(CalenderException.class, () -> scheduleService.joinCalenderItem(request));

        assertEquals("USER_ALREADY_IN_CALENDAR_ITEM", exception.getReason());
        verify(calenderItemRepository, never()).save(any());
    }

}
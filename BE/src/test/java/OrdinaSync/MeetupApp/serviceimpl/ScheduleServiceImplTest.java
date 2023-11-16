package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateCalenderItemRequest;
import OrdinaSync.MeetupApp.request.GetCalenderItemsRequest;
import OrdinaSync.MeetupApp.response.GetCalenderItemsResponse;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import OrdinaSync.MeetupApp.serviceimpl.exception.DateException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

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
    void createScheduleItemHappy() {
        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(LocalDateTime.now().plusMinutes(10));
        request.setEndTime(LocalDateTime.now().plusHours(1));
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
    void createScheduleItemTitleTooLongOrEmpty(String passedInValue) {

        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle(passedInValue);
        request.setLocation("location");
        request.setStartTime(LocalDateTime.now().plusMinutes(10));
        request.setEndTime(LocalDateTime.now().plusHours(1));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        ArgumentLengthException exception = assertThrows(ArgumentLengthException.class, () -> {
            scheduleService.createScheduleItem(request);
        });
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
    void createScheduleItemLocationTooLongOrEmpty(String passedInValue) {

        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation(passedInValue);
        request.setStartTime(LocalDateTime.now().plusMinutes(10));
        request.setEndTime(LocalDateTime.now().plusHours(1));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        ArgumentLengthException exception = assertThrows(ArgumentLengthException.class, () -> {
            scheduleService.createScheduleItem(request);
        });
        //assert
        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        if (passedInValue.length() > 200) {
            assertEquals("LOCATION_IS_TOO_LONG", exception.getReason());
        } else {
            assertEquals("LOCATION_IS_EMPTY", exception.getReason());
        }
    }

    @Test
    void createScheduleItemStartDateInPast() {
        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(LocalDateTime.now().minusDays(10));
        request.setEndTime(LocalDateTime.now().plusHours(1).minusDays(10));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        DateException exception = assertThrows(DateException.class, () -> {
            scheduleService.createScheduleItem(request);
        });

        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        assertEquals("START_DATE_IN_PAST", exception.getReason());

    }

    @Test
    void createScheduleItemStartDateAfterEndDate() {
        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(LocalDateTime.now().plusHours(2));
        request.setEndTime(LocalDateTime.now().plusHours(1));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        DateException exception = assertThrows(DateException.class, () -> {
            scheduleService.createScheduleItem(request);
        });

        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        assertEquals("START_DATE_AFTER_END_DATE", exception.getReason());
    }

    @Test
    void createScheduleItemStartDateEqualsEndDate() {

        CreateCalenderItemRequest request = new CreateCalenderItemRequest();
        request.setTitle("title");
        request.setLocation("location");
        request.setStartTime(LocalDateTime.now().plusHours(2));
        request.setEndTime(LocalDateTime.now().plusHours(2));
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        DateException exception = assertThrows(DateException.class, () -> {
            scheduleService.createScheduleItem(request);
        });

        verify(calenderItemRepository, never()).save(any(CalenderItem.class));
        assertEquals("START_DATE_EQUALS_END_DATE", exception.getReason());
    }


    @Test
    void getScheduleItemsHappy() {

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(LocalDateTime.now().plusMinutes(10));
        calenderItem.setEndTime(LocalDateTime.now().plusHours(1));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(LocalDateTime.now().plusMinutes(100));
        calenderItem2.setEndTime(LocalDateTime.now().plusHours(3));
        calenderItem2.setOwnerId(1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));

        when(calenderItemRepository.getAllByStartTimeAfterAndStartTimeBeforeAndOwnerId(any(), any(), any())).thenReturn(java.util.List.of(calenderItem, calenderItem2));

        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setUserIdToGetScheduleFrom(1L);
        request.setStartTime(LocalDateTime.now().minusDays(1));
        request.setEndTime(LocalDateTime.now().plusDays(1));
        GetCalenderItemsResponse response = scheduleService.getScheduleItems(request);

        verify(calenderItemRepository, atMostOnce()).getAllByStartTimeAfterAndStartTimeBeforeAndOwnerId(any(), any(), any());

        //check if there are 2 items in the response list
        assertEquals(2, response.getCalenderItems().size());
    }

    @Test
    void getScheduleItemsNonExistentUser() {

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(LocalDateTime.now().plusMinutes(10));
        calenderItem.setEndTime(LocalDateTime.now().plusHours(1));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(LocalDateTime.now().plusMinutes(100));
        calenderItem2.setEndTime(LocalDateTime.now().plusHours(3));
        calenderItem2.setOwnerId(1L);

        when(userRepository.findById(any())).thenReturn(java.util.Optional.empty());

        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setUserIdToGetScheduleFrom(1L);
        request.setStartTime(LocalDateTime.now().minusDays(1));
        request.setEndTime(LocalDateTime.now().plusDays(1));



        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            scheduleService.getScheduleItems(request);
        });

        verify(calenderItemRepository, never()).getAllByStartTimeAfterAndStartTimeBeforeAndOwnerId(any(), any(), any());
        assertEquals("USER_NOT_FOUND", exception.getMessage());
    }



    @Test
    void getScheduleItemsEndDateBeforeStartDate() {


        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(LocalDateTime.now().plusMinutes(10));
        calenderItem.setEndTime(LocalDateTime.now().plusHours(1));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(LocalDateTime.now().plusMinutes(100));
        calenderItem2.setEndTime(LocalDateTime.now().plusHours(3));
        calenderItem2.setOwnerId(1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));



        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setUserIdToGetScheduleFrom(1L);
        request.setStartTime(LocalDateTime.now().minusDays(1));
        request.setEndTime(LocalDateTime.now().minusDays(2));

        DateException exception = assertThrows(DateException.class, () -> {
            scheduleService.getScheduleItems(request);
        });

        verify(calenderItemRepository, never()).getAllByStartTimeAfterAndStartTimeBeforeAndOwnerId(any(), any(), any());
        assertEquals("START_DATE_AFTER_END_DATE", exception.getReason());
    }


    @Test
    void getScheduleItemsEndDateEqualToStartDate() {


        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation("location");
        calenderItem.setStartTime(LocalDateTime.now().plusMinutes(10));
        calenderItem.setEndTime(LocalDateTime.now().plusHours(1));
        calenderItem.setOwnerId(1L);


        CalenderItem calenderItem2 = new CalenderItem();
        calenderItem2.setId(2L);
        calenderItem2.setTitle("title 2");
        calenderItem2.setLocation("location 2");
        calenderItem2.setStartTime(LocalDateTime.now().plusMinutes(100));
        calenderItem2.setEndTime(LocalDateTime.now().plusHours(3));
        calenderItem2.setOwnerId(1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        userEntity.setUserRoles(null);
        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));



        GetCalenderItemsRequest request = new GetCalenderItemsRequest();
        request.setUserIdToGetScheduleFrom(1L);
        request.setStartTime(LocalDateTime.now().minusDays(1));
        request.setEndTime(LocalDateTime.now().minusDays(1));

        DateException exception = assertThrows(DateException.class, () -> {
            scheduleService.getScheduleItems(request);
        });

        verify(calenderItemRepository, never()).getAllByStartTimeAfterAndStartTimeBeforeAndOwnerId(any(), any(), any());
        assertEquals("START_DATE_EQUAL_TO_END_DATE", exception.getReason());
    }
}
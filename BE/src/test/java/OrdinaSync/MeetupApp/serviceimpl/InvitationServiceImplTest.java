package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.*;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.InvitationRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateInvitationRequest;
import OrdinaSync.MeetupApp.request.UpdateInvitationRequest;
import OrdinaSync.MeetupApp.response.GetInvitationsResponse;
import OrdinaSync.MeetupApp.response.GetSentInvitationsResponse;
import OrdinaSync.MeetupApp.serviceimpl.exception.InvalidArgumentException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class InvitationServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private InvitationRepository invitationRepository;
    @Mock
    private CalenderItemRepository calenderItemRepository;
    @Mock
    private AccessToken requestAccessToken;

    private AutoCloseable autoCloseable;
    private InvitationServiceImpl invitationService;

    @BeforeEach
    void setup(){
        autoCloseable = MockitoAnnotations.openMocks(this);
        invitationService = new InvitationServiceImpl(requestAccessToken, calenderItemRepository, invitationRepository, userRepository);
    }
    @AfterEach
    void tearDown() throws Exception{
        autoCloseable.close();
    }

    @Test
    public void createInvitation_Happy() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));


        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(calenderItemRepository.findById(any())).thenReturn(Optional.of(calenderItem));

        CreateInvitationRequest request = CreateInvitationRequest.builder()
                .sender(sender.getId())
                .receiver(receiver.getId())
                .event(calenderItem.getId())
                .build();

        invitationService.createInvitation(request);
        verify(invitationRepository).save(any());
    }

    @Test
    public void createInvitationNullSender() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(calenderItemRepository.findById(any())).thenReturn(Optional.of(calenderItem));

        CreateInvitationRequest request = CreateInvitationRequest.builder()
                .sender(null)
                .receiver(receiver.getId())
                .event(calenderItem.getId())
                .build();

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> invitationService.createInvitation(request));
        verify(invitationRepository, never()).save(any());
    }

    @Test
    public void createInvitationNullReceiver() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(calenderItemRepository.findById(any())).thenReturn(Optional.of(calenderItem));

        CreateInvitationRequest request = CreateInvitationRequest.builder()
                .sender(sender.getId())
                .receiver(receiver.getId())
                .event(calenderItem.getId())
                .build();

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> invitationService.createInvitation(request));
        verify(invitationRepository, never()).save(any());
    }

    @Test
    public void createInvitationNullEvent() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calendar = new CalenderItem();

        when(requestAccessToken.getUserId()).thenReturn(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));

        CreateInvitationRequest request = CreateInvitationRequest.builder()
                .sender(sender.getId())
                .receiver(receiver.getId())
                .event(calendar.getId())
                .build();

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> invitationService.createInvitation(request));
        verify(invitationRepository, never()).save(any());
    }

    @Test
    public void getInvitations_Happy() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        InvitationEntity invitation = new InvitationEntity();
        invitation.setId(1L);
        invitation.setSender(sender);
        invitation.setReceiver(receiver);
        invitation.setEvent(calenderItem);
        invitation.setStatus(StatusEnum.PENDING);

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(invitationRepository.findAllByReceiverIdAndStatus(2L, StatusEnum.PENDING)).thenReturn(List.of(invitation));

        GetInvitationsResponse response = invitationService.getInvitations();

        verify(invitationRepository, atMostOnce()).findAllByReceiverIdAndStatus(2L, StatusEnum.PENDING);

        assertEquals(1, response.getInvitations().size());

    }

    @Test
    public void getSentInvitations_Happy() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        InvitationEntity invitation = new InvitationEntity();
        invitation.setId(1L);
        invitation.setSender(sender);
        invitation.setReceiver(receiver);
        invitation.setEvent(calenderItem);
        invitation.setStatus(StatusEnum.PENDING);

        when(requestAccessToken.getUserId()).thenReturn(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(invitationRepository.findAllBySenderId(1L)).thenReturn(List.of(invitation));

        GetSentInvitationsResponse response = invitationService.getSentInvitations();

        verify(invitationRepository, atMostOnce()).findAllBySenderId(1L);

        assertEquals(1, response.getInvitations().size());
    }

    @Test
    public void getInvitationsEmpty() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(invitationRepository.findAllByReceiverIdAndStatus(2L, StatusEnum.PENDING)).thenReturn(List.of());

        GetInvitationsResponse response = invitationService.getInvitations();

        verify(invitationRepository, atMostOnce()).findAllByReceiverIdAndStatus(2L, StatusEnum.PENDING);

        assertEquals(0, response.getInvitations().size());
    }

    @Test
    public void getSentInvitationsEmpty() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(invitationRepository.findAllBySenderId(1L)).thenReturn(List.of());

        GetSentInvitationsResponse response = invitationService.getSentInvitations();

        verify(invitationRepository, atMostOnce()).findAllBySenderId(1L);

        assertEquals(0, response.getInvitations().size());
    }

    @Test
    public void updateInvitation_Happy() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(calenderItemRepository.findById(any())).thenReturn(Optional.of(calenderItem));

        InvitationEntity invitation = new InvitationEntity();
        invitation.setId(1L);
        invitation.setSender(sender);
        invitation.setReceiver(receiver);
        invitation.setEvent(calenderItem);
        invitation.setStatus(StatusEnum.PENDING);

        when(invitationRepository.findById(1L)).thenReturn(Optional.of(invitation));

        UpdateInvitationRequest updateRequest = UpdateInvitationRequest.builder()
                .id(1L)
                .status(StatusEnum.ACCEPTED)
                .build();

        invitationService.updateInvitation(updateRequest);

        verify(invitationRepository, atMostOnce()).save(any());
    }

//    @Test
//    public void updateInvitationNull() {
//        UserEntity sender = new UserEntity();
//        UserEntity receiver = new UserEntity();
//        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
//        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
//        sender.setId(1L);
//        sender.setUsername("user1");
//        sender.setPassword("pass");
//        sender.setUserRoles(Set.of(userRole1));
//
//        receiver.setId(2L);
//        receiver.setUsername("user2");
//        receiver.setPassword("pass");
//        receiver.setUserRoles(Set.of(userRole2));
//
//        CalenderItem calenderItem = new CalenderItem();
//        calenderItem.setId(1L);
//        calenderItem.setTitle("title");
//        calenderItem.setLocation(LocationEnum.Office_1);
//        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
//        calenderItem.setTime(ShiftEnum.MORNING);
//        calenderItem.setOwnerId(1L);
//
//        when(requestAccessToken.getUserId()).thenReturn(2L);
//        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
//        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
//        when(calenderItemRepository.findById(any())).thenReturn(Optional.of(calenderItem));
//
//        when(invitationRepository.findById(1L)).thenReturn(Optional.empty());
//
//        UpdateInvitationRequest updateRequest = UpdateInvitationRequest.builder()
//                .id(1L)
//                .status(StatusEnum.ACCEPTED)
//                .build();
//
//        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> invitationService.updateInvitation(updateRequest));
//
//        verify(invitationRepository, never()).save(any());
//    }

    @Test
    public void updateInvitationInvalidStatus() {
        UserEntity sender = new UserEntity();
        UserEntity receiver = new UserEntity();
        UserRoleEntity userRole1 = new UserRoleEntity(1L, RoleEnum.USER, sender);
        UserRoleEntity userRole2 = new UserRoleEntity(2L, RoleEnum.USER, receiver);
        sender.setId(1L);
        sender.setUsername("user1");
        sender.setPassword("pass");
        sender.setUserRoles(Set.of(userRole1));

        receiver.setId(2L);
        receiver.setUsername("user2");
        receiver.setPassword("pass");
        receiver.setUserRoles(Set.of(userRole2));

        CalenderItem calenderItem = new CalenderItem();
        calenderItem.setId(1L);
        calenderItem.setTitle("title");
        calenderItem.setLocation(LocationEnum.Office_1);
        calenderItem.setDate(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)));
        calenderItem.setTime(ShiftEnum.MORNING);
        calenderItem.setOwnerId(1L);

        when(requestAccessToken.getUserId()).thenReturn(2L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(userRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(calenderItemRepository.findById(any())).thenReturn(Optional.of(calenderItem));

        InvitationEntity invitation = new InvitationEntity();
        invitation.setId(1L);
        invitation.setSender(sender);
        invitation.setReceiver(receiver);
        invitation.setEvent(calenderItem);
        invitation.setStatus(StatusEnum.PENDING);

        when(invitationRepository.findById(1L)).thenReturn(Optional.of(invitation));

        UpdateInvitationRequest updateRequest = UpdateInvitationRequest.builder()
                .id(1L)
                .status(null)
                .build();

        InvalidArgumentException exception = assertThrows(InvalidArgumentException.class, () -> invitationService.updateInvitation(updateRequest));

        verify(invitationRepository, never()).save(any());
    }
}
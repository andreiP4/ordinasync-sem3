package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.InvitationEntity;
import OrdinaSync.MeetupApp.entity.StatusEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
import OrdinaSync.MeetupApp.repository.InvitationRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateInvitationRequest;
import OrdinaSync.MeetupApp.request.UpdateInvitationRequest;
import OrdinaSync.MeetupApp.response.CreateInvitationResponse;
import OrdinaSync.MeetupApp.response.GetInvitationsResponse;
import OrdinaSync.MeetupApp.response.GetSentInvitationsResponse;
import OrdinaSync.MeetupApp.response.UpdateInvitationResponse;
import OrdinaSync.MeetupApp.service.InvitationService;
import OrdinaSync.MeetupApp.serviceimpl.exception.InvalidArgumentException;
import OrdinaSync.MeetupApp.serviceimpl.exception.UnauthorizedDataAccessException;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@AllArgsConstructor
public class InvitationServiceImpl implements InvitationService {
    private AccessToken requestAccessToken;
    private final CalenderItemRepository calenderItemRepository;
    private final InvitationRepository invitationRepository;
    private final UserRepository userRepository;

    @Override
    public CreateInvitationResponse createInvitation(CreateInvitationRequest request) {
        Optional<UserEntity> sender = userRepository.findById(requestAccessToken.getUserId());
        Optional<UserEntity> receiver = userRepository.findById(request.getReceiver());
        if (sender.isEmpty()) {
            throw new EntityNotFoundException("SENDER_NOT_FOUND");
        }
        if (receiver.isEmpty()) {
            throw new EntityNotFoundException("RECEIVER_NOT_FOUND");
        }
        Optional<CalenderItem> calenderItem = calenderItemRepository.findById(request.getEvent());
        if (calenderItem.isEmpty()) {
            throw new EntityNotFoundException("CALENDAR_ITEM_NOT_FOUND");
        }
        if (!Objects.equals(requestAccessToken.getUserId(), calenderItem.get().getOwnerId())) {
            throw new UnauthorizedDataAccessException("NOT_OWN_CALENDAR");
        }

        InvitationEntity invitation = InvitationEntity.builder()
                .sender(sender.get())
                .receiver(receiver.get())
                .event(calenderItem.get())
                .status(StatusEnum.PENDING)
                .build();

        invitationRepository.save(invitation);
        return CreateInvitationResponse.builder()
                .message("Invitation for " + calenderItem.get().getTitle() + " sent to " + receiver.get().getUsername())
                .build();
    }

    @Override
    public UpdateInvitationResponse updateInvitation(UpdateInvitationRequest request) {
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        Optional<InvitationEntity> invitation = invitationRepository.findById(request.getId());
        if (invitation.isEmpty()) {
            throw new EntityNotFoundException("INVITATION_NOT_FOUND");
        }
        if (!Objects.equals(userEntity.get().getId(), invitation.get().getReceiver().getId())) {
            throw new UnauthorizedDataAccessException("NOT_OWN_INVITATION");
        }
        if (request.getStatus() != StatusEnum.ACCEPTED && request.getStatus() != StatusEnum.REJECTED) {
            throw new InvalidArgumentException("INVALID_STATUS");
        }
        invitation.get().setStatus(request.getStatus());
        invitationRepository.save(invitation.get());

        if (request.getStatus() == StatusEnum.ACCEPTED) {
            CalenderItem event = invitation.get().getEvent();
            UserEntity receiver = invitation.get().getReceiver();

            // Create a new list of attendees by copying the existing list
            List<UserEntity> attendees = new ArrayList<>(event.getAttendees());

            // Add the receiver to the list of attendees
            attendees.add(receiver);

            // Set the updated attendees list back to the event
            event.setAttendees(attendees);

            // Save the updated event
            calenderItemRepository.save(event);

            // Optionally, you can delete the invitation
            // invitationRepository.delete(invitation.get());
        }

        return UpdateInvitationResponse.builder()
                .message("Your response was saved.")
                .build();
    }

    @Override
    public GetInvitationsResponse getInvitations() {
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        List<InvitationEntity> invitations = invitationRepository.findAllByReceiverIdAndStatus(userEntity.get().getId(), StatusEnum.PENDING);

        return GetInvitationsResponse.builder()
                .invitations(invitations)
                .build();
    }

    @Override
    public GetSentInvitationsResponse getSentInvitations() {
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()) {
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        List<InvitationEntity> invitations = invitationRepository.findAllBySenderId(userEntity.get().getId());

        return GetSentInvitationsResponse.builder()
                .invitations(invitations)
                .build();
    }
}

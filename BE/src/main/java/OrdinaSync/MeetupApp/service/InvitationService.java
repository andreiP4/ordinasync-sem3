package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.CreateInvitationRequest;
import OrdinaSync.MeetupApp.request.UpdateInvitationRequest;
import OrdinaSync.MeetupApp.response.CreateInvitationResponse;
import OrdinaSync.MeetupApp.response.GetInvitationsResponse;
import OrdinaSync.MeetupApp.response.GetSentInvitationsResponse;
import OrdinaSync.MeetupApp.response.UpdateInvitationResponse;

public interface InvitationService {
    CreateInvitationResponse createInvitation(CreateInvitationRequest request);
    UpdateInvitationResponse updateInvitation(UpdateInvitationRequest request);
    GetInvitationsResponse getInvitations();
    GetSentInvitationsResponse getSentInvitations();

}

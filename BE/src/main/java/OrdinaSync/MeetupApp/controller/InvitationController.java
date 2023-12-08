package OrdinaSync.MeetupApp.controller;

import OrdinaSync.MeetupApp.request.CreateInvitationRequest;
import OrdinaSync.MeetupApp.request.UpdateInvitationRequest;
import OrdinaSync.MeetupApp.response.CreateInvitationResponse;
import OrdinaSync.MeetupApp.response.GetInvitationsResponse;
import OrdinaSync.MeetupApp.response.GetSentInvitationsResponse;
import OrdinaSync.MeetupApp.response.UpdateInvitationResponse;
import OrdinaSync.MeetupApp.service.InvitationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@Controller
@RequestMapping("/invitations")
public class InvitationController {
    private final InvitationService invitationService;

    @PostMapping("/create")
    public ResponseEntity<CreateInvitationResponse> createInvitation(@RequestBody CreateInvitationRequest request) {
        return ResponseEntity.ok().body(invitationService.createInvitation(request));
    }

    @PutMapping("/update")
    public ResponseEntity<UpdateInvitationResponse> updateInvitation(@RequestBody UpdateInvitationRequest request) {
        return ResponseEntity.ok().body(invitationService.updateInvitation(request));
    }

    @GetMapping("/received")
    public ResponseEntity<GetInvitationsResponse> getInvitations() {
        return ResponseEntity.ok().body(invitationService.getInvitations());
    }

    @GetMapping("/sent")
    public ResponseEntity<GetSentInvitationsResponse> getSentInvitations() {
        return ResponseEntity.ok().body(invitationService.getSentInvitations());
    }
}

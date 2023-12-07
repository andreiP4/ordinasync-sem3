package OrdinaSync.MeetupApp.response;

import OrdinaSync.MeetupApp.entity.InvitationEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetInvitationsResponse {
    private List<InvitationEntity> invitations;
}

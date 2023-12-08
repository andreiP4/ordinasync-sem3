package OrdinaSync.MeetupApp.request;

import OrdinaSync.MeetupApp.entity.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateInvitationRequest {
    private Long id;
    private StatusEnum status;
}

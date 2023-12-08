package OrdinaSync.MeetupApp.request;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import OrdinaSync.MeetupApp.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateInvitationRequest {
    private UserEntity sender;
    private UserEntity receiver;
    private CalenderItem event;
}

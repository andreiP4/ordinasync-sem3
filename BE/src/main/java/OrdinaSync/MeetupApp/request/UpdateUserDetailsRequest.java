package OrdinaSync.MeetupApp.request;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateUserDetailsRequest {
    private int userId;
    private String bio;
    private byte[] avatar;
    private String password;
    private String oldPassword;
}

package OrdinaSync.MeetupApp.response;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDetailsResponse {
    private long id;
    private String username;
    private String email;
    private byte[] avatar;
    private String bio;
}

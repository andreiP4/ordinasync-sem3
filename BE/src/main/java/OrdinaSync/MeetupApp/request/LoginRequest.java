package OrdinaSync.MeetupApp.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class LoginRequest {
    private String username;
    private String password;
}
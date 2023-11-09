package OrdinaSync.MeetupApp.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class LoginRequest {
    private String name;
    private String password;

    public String getUsername() {

        return null;
    }
}
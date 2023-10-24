package OrdinaSync.MeetupApp.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginResponse {
    private String name;

    public LoginResponse(String name) {
        this.name = name;
    }
}
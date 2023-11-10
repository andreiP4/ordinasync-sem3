package OrdinaSync.MeetupApp.response;

import lombok.*;
import org.aspectj.internal.lang.annotation.ajcDeclareEoW;

@Data
@Builder
@AllArgsConstructor
public class LoginResponse {
    private String accessToken;
}

package OrdinaSync.MeetupApp.response;

import lombok.Getter;
import lombok.Setter;
import org.aspectj.internal.lang.annotation.ajcDeclareEoW;

@Setter
@Getter
public class LoginResponse {
    private String name;
    private String message;
    private String accessToken; // New field for access token


    public LoginResponse(String name, String message, String accessToken) {
        this.name = name;
        this.message = message;
        this.accessToken = accessToken;
    }

    public LoginResponse(String username) {

    }

    public boolean isSuccessful() {
        // Define the criteria for success here
        // For example, if the message contains "successful," consider it a success
        return message != null && message.contains("successful");
    }

    public static class LoginResponseBuilder {
        private String name;
        private String message;
        private String accessToken;

        public LoginResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public LoginResponseBuilder message(String message) {
            this.message = message;
            return this;
        }

        public LoginResponseBuilder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public LoginResponse build() {
            return new LoginResponse(name, message, accessToken);
        }
    }

    // Static method to create a builder instance
    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }
}
package OrdinaSync.MeetupApp.config.security.auth.token;

public interface AccessTokenEncoder {
    String encode(AccessToken accessToken);
}

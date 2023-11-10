package OrdinaSync.MeetupApp.config.security.auth.token;

public interface AccessTokenDecoder {
    AccessToken decode(String accessTokenEncoded);
}

package OrdinaSync.MeetupApp.serviceimpl.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@Builder
@RequiredArgsConstructor
public class ErrorResponse {
    private final Timestamp timestamp = new Timestamp(System.currentTimeMillis());
    private final int status;
    private final String error;
    private final String message;
}

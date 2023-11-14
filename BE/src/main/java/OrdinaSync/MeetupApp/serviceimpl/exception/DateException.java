package OrdinaSync.MeetupApp.serviceimpl.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


public class DateException extends ResponseStatusException {
    public DateException(String reason) {
        super(HttpStatus.BAD_REQUEST, reason);
    }
}
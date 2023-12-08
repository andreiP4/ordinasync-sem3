package OrdinaSync.MeetupApp.serviceimpl.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


public class CalenderException extends ResponseStatusException {
    public CalenderException(String reason) {
        super(HttpStatus.BAD_REQUEST, reason);
    }
}
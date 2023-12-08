package OrdinaSync.MeetupApp.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class CreateEventItemResponse {
    private String message;
}

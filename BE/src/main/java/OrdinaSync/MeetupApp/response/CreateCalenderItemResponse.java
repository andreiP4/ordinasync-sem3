package OrdinaSync.MeetupApp.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CreateCalenderItemResponse {
    private String message;
}

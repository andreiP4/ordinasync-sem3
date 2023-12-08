package OrdinaSync.MeetupApp.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateEventItemRequest {
    private String title;

    private String location;

    private Date startTime;

    private Date endTime;
}

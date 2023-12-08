package OrdinaSync.MeetupApp.request;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCalenderItemRequest {
    private Long id;
    private String title;

    private String location;

    private Date startTime;

    private Date endTime;
}

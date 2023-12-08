package OrdinaSync.MeetupApp.request;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class GetCalenderItemsRequest {
    private Date startTime;
    private Date endTime;
}

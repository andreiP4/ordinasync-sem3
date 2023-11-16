package OrdinaSync.MeetupApp.request;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class GetCalenderItemsRequest {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private long userIdToGetScheduleFrom;
}

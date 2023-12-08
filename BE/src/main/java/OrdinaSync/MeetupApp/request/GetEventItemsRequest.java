package OrdinaSync.MeetupApp.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class GetEventItemsRequest {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}

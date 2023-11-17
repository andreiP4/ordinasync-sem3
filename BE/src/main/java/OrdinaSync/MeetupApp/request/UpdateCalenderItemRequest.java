package OrdinaSync.MeetupApp.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCalenderItemRequest {
    private Long id;
    private String location;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}

package OrdinaSync.MeetupApp.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateEventItemRequest {
    private String title;

    private String location;

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}

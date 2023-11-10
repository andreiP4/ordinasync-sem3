package OrdinaSync.MeetupApp.request;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCalenderItemRequest {
    private Long id;
    private String title;

    private String location;

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}

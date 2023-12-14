package OrdinaSync.MeetupApp.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class LeaveCalenderItemRequest {
    private long calenderItemId;
    private long userid;
}

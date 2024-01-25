package OrdinaSync.MeetupApp.request;

import OrdinaSync.MeetupApp.entity.LocationEnum;
import OrdinaSync.MeetupApp.entity.ShiftEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCalenderItemRequest {
    private Long id;
    private LocationEnum location;

    private Date Date;

    private ShiftEnum timeslot;
}

package OrdinaSync.MeetupApp.request;

import OrdinaSync.MeetupApp.entity.LocationEnum;
import OrdinaSync.MeetupApp.entity.ShiftEnum;
import lombok.*;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCalenderItemRequest {
    private Long id;
    private String title;

    private LocationEnum location;

    private Date Date;

    private ShiftEnum timeslot;
}

package OrdinaSync.MeetupApp.request;

import OrdinaSync.MeetupApp.entity.LocationEnum;
import OrdinaSync.MeetupApp.entity.ShiftEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateEventItemRequest {
    private String title;

    private LocationEnum location;

    private Date date;

    private ShiftEnum timeslot;
}

package OrdinaSync.MeetupApp.response;

import OrdinaSync.MeetupApp.entity.LocationEnum;
import OrdinaSync.MeetupApp.entity.ShiftEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
public class CreateCalenderItemResponse {
    private Long id;
    private String title;

    private LocationEnum location;

    private Date Date;

    private ShiftEnum timeslot;

    private boolean isEvent;
}

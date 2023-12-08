package OrdinaSync.MeetupApp.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class GetEventItemsRequest {
    private Date startTime;
    private Date endTime;
}

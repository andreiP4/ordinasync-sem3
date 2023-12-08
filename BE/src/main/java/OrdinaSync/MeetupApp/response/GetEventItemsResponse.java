package OrdinaSync.MeetupApp.response;

import OrdinaSync.MeetupApp.entity.EventItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetEventItemsResponse {
    private List<EventItem> eventItems;
}

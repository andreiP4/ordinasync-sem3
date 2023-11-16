package OrdinaSync.MeetupApp.response;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Setter
@Getter
public class GetCalenderItemsResponse {
    List<CalenderItem> calenderItems;
}

package OrdinaSync.MeetupApp.request;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class JoinCalenderItemRequest {
    private long calenderItemId;
    private long userid;
}

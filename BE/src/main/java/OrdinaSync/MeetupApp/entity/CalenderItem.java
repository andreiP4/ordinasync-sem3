package OrdinaSync.MeetupApp.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Date;

@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "calender_item")
public class CalenderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column
    @JoinColumn(name = "id")
    private Long ownerId;

    @ManyToMany
    @JoinTable(
            name = "calender_item_attendees",
            joinColumns = @JoinColumn(name = "calender_item_id"),
            inverseJoinColumns = @JoinColumn(name = "attendees_id")
    )
    private List<UserEntity> attendees;


    @Column(length = 100)
    private String title;

    @Column
    private LocationEnum location;

    @Column
    private Date date;

    @Column
    private ShiftEnum time;

    @Column
    private boolean isEvent;

    // No need for explicit constructors, getters, setters, equals, hashCode, or toString
    // Lombok's @Data annotation takes care of these.
}
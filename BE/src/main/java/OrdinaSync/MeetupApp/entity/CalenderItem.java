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
public class CalenderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column
    @JoinColumn(name = "id")
    private Long ownerId;

    @ManyToMany
    private List<UserEntity> attendees;


    @Column(length = 100)
    private String title;

    @Column(length = 200)
    private String location;

    @Column
    private Date startTime;

    @Column
    private Date endTime;

    // No need for explicit constructors, getters, setters, equals, hashCode, or toString
    // Lombok's @Data annotation takes care of these.
}
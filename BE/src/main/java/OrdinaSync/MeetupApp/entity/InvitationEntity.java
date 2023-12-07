package OrdinaSync.MeetupApp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "invitation")
public class InvitationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "sender_id")
    private Long senderId;

    @JoinColumn(name = "receiver_id")
    private Long receiverId;

    @JoinColumn(name = "event_id")
    private Long eventId;

    @Column
    @NotNull
    private StatusEnum status;
}

package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.EventItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EventItemRepository extends JpaRepository<EventItem, Long> {
    List<EventItem> getAllByStartTimeAfterAndEndTimeBefore(LocalDateTime startTime, LocalDateTime endTime);
}

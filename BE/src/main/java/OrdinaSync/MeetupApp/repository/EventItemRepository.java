package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.EventItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface EventItemRepository extends JpaRepository<EventItem, Long> {
    List<EventItem> getAllByStartTimeAfterAndEndTimeBefore(Date startTime, Date endTime);
}

package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.EventItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventItemRepository extends JpaRepository<EventItem, Long> {
}

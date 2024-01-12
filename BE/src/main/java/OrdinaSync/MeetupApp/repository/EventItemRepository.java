package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.EventItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface EventItemRepository extends JpaRepository<EventItem, Long> {
    List<EventItem> getAllByDateBetween(Date start, Date end);
}

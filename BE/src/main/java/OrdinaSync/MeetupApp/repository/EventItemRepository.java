package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.EventItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface EventItemRepository extends JpaRepository<EventItem, Long> {
    @Query(value = "SELECT * FROM event_item " +
            "WHERE start_time > :startTime AND end_time < :endTime",
            nativeQuery = true)
    List<EventItem> getAllByStartTimeAfterAndEndTimeBefore(@Param("startTime") Date startTime, @Param("endTime") Date endTime);
}

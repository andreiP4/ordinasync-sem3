package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Repository
public interface CalenderItemRepository extends JpaRepository<CalenderItem, Long> {


    List<CalenderItem> getAllByStartTimeAfterAndEndTimeBeforeAndOwnerId( Date startTime, Date endTime, Long ownerId);
}

package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalenderItemRepository extends JpaRepository<CalenderItem, Long> {
}

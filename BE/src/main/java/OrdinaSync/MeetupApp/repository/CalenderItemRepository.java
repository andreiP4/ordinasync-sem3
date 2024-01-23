package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.CalenderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Repository
public interface CalenderItemRepository extends JpaRepository<CalenderItem, Long> {




    @Query("SELECT ci " +
            "FROM CalenderItem ci " +
            "WHERE (ci.ownerId = :ownerId OR ci.attendees = NULL OR :ownerId IN (SELECT u.id FROM UserEntity u JOIN ci.attendees a WHERE u = a))" +
            "AND ci.date BETWEEN :start AND :end")
    List<CalenderItem> getAllOwnCalendarItems(
            @Param("start") Date start,
            @Param("end") Date end,
            @Param("ownerId") Long ownerId
    );
}

package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.InvitationEntity;
import OrdinaSync.MeetupApp.entity.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvitationRepository extends JpaRepository<InvitationEntity, Long> {
    List<InvitationEntity> findAllByReceiverId(Long id);
    List<InvitationEntity> findAllByEventId(Long id);
    List<InvitationEntity> findAllBySenderId(Long id);
    List<InvitationEntity> findAllBySenderIdAndStatus(Long id, StatusEnum status);
    List<InvitationEntity> findAllByReceiverIdAndStatus(Long id, StatusEnum status);
    List<InvitationEntity> findAllBySenderIdAndStatusAndEventId(Long id, StatusEnum status, Long eventId);
}

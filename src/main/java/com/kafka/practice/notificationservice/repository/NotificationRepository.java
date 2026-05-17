package com.kafka.practice.notificationservice.repository;

import com.kafka.practice.notificationservice.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipient(String recipient);
    List<Notification> findByStatus(Notification.NotificationStatus status);
    List<Notification> findByReferenceId(String referenceId);
    List<Notification> findByType(Notification.NotificationType type);
}

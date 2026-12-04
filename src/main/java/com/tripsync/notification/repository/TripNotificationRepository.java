package com.tripsync.notification.repository;

import com.tripsync.notification.entity.TripNotification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TripNotificationRepository extends JpaRepository<TripNotification, Long> {
    List<TripNotification> findAllByRecipientIdOrderByCreatedAtDesc(Long recipientId);
    Optional<TripNotification> findByIdAndRecipientId(Long notificationId, Long recipientId);
}

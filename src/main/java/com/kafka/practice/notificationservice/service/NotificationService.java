package com.kafka.practice.notificationservice.service;

import com.kafka.practice.notificationservice.dto.NotificationDto;
import com.kafka.practice.notificationservice.dto.OrderDto;
import com.kafka.practice.notificationservice.dto.OrderEvent;
import com.kafka.practice.notificationservice.entity.Notification;
import com.kafka.practice.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;

//     ============================================================
//     TODO: Add @KafkaListener methods here when practicing Kafka

     @KafkaListener(topics = "bhahi", groupId = "bhahi-group3")

     public OrderEvent getAllOrders(OrderEvent response) {
         System.err.println(response);
         return  response;
     }

//     public void handleOrderCreated(OrderEventDto order) {
//         log.info("Received order-created event: {}", order.getId());
//         NotificationDto.CreateRequest req = NotificationDto.CreateRequest.builder()
//             .subject("Order Confirmed - #" + order.getId())
//             .message("Your order has been placed successfully!")
//             .type(Notification.NotificationType.EMAIL)
//             .referenceId(String.valueOf(order.getId()))
//             .referenceType("ORDER")
//             .build();
//         send(req);
//     }
//
//     @KafkaListener(topics = "${kafka.topic.stock-updated}", groupId = "${spring.kafka.consumer.group-id}")
//     public void handleStockUpdated(ProductEventDto product) {
//         if (product.getAvailableQuantity() <= 5) {
//             log.warn("Low stock alert for: {}", product.getSku());
//             NotificationDto.CreateRequest req = NotificationDto.CreateRequest.builder()
//                 .recipient("admin@store.com")
//                 .subject("Low Stock Alert: " + product.getName())
//                 .message("Only " + product.getAvailableQuantity() + " units left for " + product.getSku())
//                 .type(Notification.NotificationType.EMAIL)
//                 .referenceId(product.getSku())
//                 .referenceType("INVENTORY")
//                 .build();
//             send(req);
//         }
//     }
    // ============================================================

    @Transactional
    public NotificationDto.Response send(NotificationDto.CreateRequest request) {
        log.info("Sending {} notification to: {}", request.getType(), request.getRecipient());

        Notification notification = Notification.builder()
                .recipient(request.getRecipient())
                .subject(request.getSubject())
                .message(request.getMessage())
                .type(request.getType())
                .referenceId(request.getReferenceId())
                .referenceType(request.getReferenceType())
                .status(Notification.NotificationStatus.PENDING)
                .build();

        try {
            // Simulated send — plug in JavaMailSender / Twilio / FCM here
            log.info("[{}] To: {} | Subject: {} | Body: {}",
                    request.getType(), request.getRecipient(), request.getSubject(), request.getMessage());

            notification.setStatus(Notification.NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());
            log.info("Notification sent successfully to {}", request.getRecipient());

        } catch (Exception e) {
            notification.setStatus(Notification.NotificationStatus.FAILED);
            log.error("Failed to send notification to {}: {}", request.getRecipient(), e.getMessage());
        }

        return toResponse(notificationRepository.save(notification));
    }

    @Transactional(readOnly = true)
    public List<NotificationDto.Response> getAll() {
        return notificationRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public NotificationDto.Response getById(Long id) {
        return toResponse(notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found: " + id)));
    }

    @Transactional(readOnly = true)
    public List<NotificationDto.Response> getByRecipient(String recipient) {
        return notificationRepository.findByRecipient(recipient).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NotificationDto.Response> getByStatus(Notification.NotificationStatus status) {
        return notificationRepository.findByStatus(status).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NotificationDto.Response> getByReferenceId(String referenceId) {
        return notificationRepository.findByReferenceId(referenceId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    private NotificationDto.Response toResponse(Notification n) {
        return NotificationDto.Response.builder()
                .id(n.getId())
                .recipient(n.getRecipient())
                .subject(n.getSubject())
                .message(n.getMessage())
                .type(n.getType())
                .status(n.getStatus())
                .referenceId(n.getReferenceId())
                .referenceType(n.getReferenceType())
                .createdAt(n.getCreatedAt())
                .sentAt(n.getSentAt())
                .build();
    }
}

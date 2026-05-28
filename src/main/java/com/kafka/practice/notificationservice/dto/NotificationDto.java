package com.kafka.practice.notificationservice.dto;

import com.kafka.practice.notificationservice.entity.Notification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class NotificationDto {

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class CreateRequest {
        @NotBlank(message = "Recipient is required")
        private String recipient;

        @NotBlank(message = "Subject is required")
        private String subject;

        @NotBlank(message = "Message is required")
        private String message;

        @NotNull(message = "Type is required")
        private Notification.NotificationType type;

        private String referenceId;
        private String referenceType;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class Response {
        private Long id;
        private String recipient;
        private String subject;
        private String message;
        private Notification.NotificationType type;
        private Notification.NotificationStatus status;
        private String referenceId;
        private String referenceType;
        private LocalDateTime createdAt;
        private LocalDateTime sentAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResponseOrder {
        private Long id;
        private String customerId;
        private String productId;
        private Integer quantity;
        private BigDecimal totalAmount;
        public enum OrderStatus {
            PENDING,
            CONFIRMED,
            PROCESSING,
            SHIPPED,
            DELIVERED,
            CANCELLED
        }
        private String shippingAddress;
        private String notes;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}

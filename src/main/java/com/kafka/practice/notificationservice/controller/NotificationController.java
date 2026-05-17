package com.kafka.practice.notificationservice.controller;

import com.kafka.practice.notificationservice.dto.NotificationDto;
import com.kafka.practice.notificationservice.entity.Notification;
import com.kafka.practice.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;

    // POST /api/notifications — Send a notification
    @PostMapping
    public ResponseEntity<NotificationDto.Response> send(@Valid @RequestBody NotificationDto.CreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(notificationService.send(request));
    }

    // GET /api/notifications — Get all notifications
    @GetMapping
    public ResponseEntity<List<NotificationDto.Response>> getAll() {
        return ResponseEntity.ok(notificationService.getAll());
    }

    // GET /api/notifications/{id} — Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<NotificationDto.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.getById(id));
    }

    // GET /api/notifications/recipient/{recipient} — Get by recipient
    @GetMapping("/recipient/{recipient}")
    public ResponseEntity<List<NotificationDto.Response>> getByRecipient(@PathVariable String recipient) {
        return ResponseEntity.ok(notificationService.getByRecipient(recipient));
    }

    // GET /api/notifications/status/{status} — Get by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<NotificationDto.Response>> getByStatus(@PathVariable Notification.NotificationStatus status) {
        return ResponseEntity.ok(notificationService.getByStatus(status));
    }

    // GET /api/notifications/reference/{referenceId} — Get by order/product ref
    @GetMapping("/reference/{referenceId}")
    public ResponseEntity<List<NotificationDto.Response>> getByReference(@PathVariable String referenceId) {
        return ResponseEntity.ok(notificationService.getByReferenceId(referenceId));
    }

    // GET /api/notifications/health — Health check
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Notification Service is UP");
    }
}

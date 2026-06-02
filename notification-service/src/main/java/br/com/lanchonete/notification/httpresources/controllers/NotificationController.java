package br.com.lanchonete.notification.httpresources.controllers;

import br.com.lanchonete.notification.core.business.notification.FindNotificationByIdUseCase;
import br.com.lanchonete.notification.core.business.notification.FindNotificationsUseCase;
import br.com.lanchonete.notification.httpresources.dtos.NotificationResponse;
import br.com.lanchonete.notification.httpresources.mappers.NotificationHttpMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final FindNotificationByIdUseCase findNotificationByIdUseCase;
    private final FindNotificationsUseCase findNotificationsUseCase;
    private final NotificationHttpMapper notificationHttpMapper;

    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(
                notificationHttpMapper.toResponse(findNotificationByIdUseCase.findById(id))
        );
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> findAll() {
        List<NotificationResponse> notifications = findNotificationsUseCase.findAll().stream()
                .map(notificationHttpMapper::toResponse)
                .toList();
        return ResponseEntity.ok(notifications);
    }
}

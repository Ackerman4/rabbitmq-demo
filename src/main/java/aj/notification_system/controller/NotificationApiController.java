package aj.notification_system.controller;

import aj.notification_system.dto.request.NotificationRequestDto;
import aj.notification_system.dto.response.NotificationResponseDto;
import aj.notification_system.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notifications")
public class NotificationApiController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<NotificationResponseDto> postNotification(NotificationRequestDto requestDto) {
        return ResponseEntity.ok(notificationService.postNotification(requestDto));
    }
}

package aj.notification_system.service.impl;

import aj.notification_system.dto.request.NotificationRequestDto;
import aj.notification_system.dto.response.NotificationResponseDto;
import aj.notification_system.factory.NotificationResponseFactory;
import aj.notification_system.service.NotificationService;
import aj.notification_system.service.RabbitMQService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final RabbitMQService rabbitMQService;

    private final NotificationResponseFactory notificationResponseFactory;

    @Override
    public NotificationResponseDto postNotification(NotificationRequestDto requestDto) {
        String id = UUID.randomUUID().toString();
        String messageStatus = rabbitMQService.postNotification(requestDto);
        return notificationResponseFactory.buildNotificationResponseDto(id, messageStatus);
    }
}

package aj.notification_system.service;

import aj.notification_system.dto.request.NotificationRequestDto;

public interface RabbitMQService {

    String postNotification(NotificationRequestDto requestDto);
}

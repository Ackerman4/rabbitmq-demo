package aj.notification_system.factory;

import aj.notification_system.dto.response.NotificationResponseDto;
import org.springframework.stereotype.Component;

@Component
public class NotificationResponseFactory {

    public NotificationResponseDto buildNotificationResponseDto(String id, String messageStatus) {
        return new NotificationResponseDto(id, messageStatus);
    }
}

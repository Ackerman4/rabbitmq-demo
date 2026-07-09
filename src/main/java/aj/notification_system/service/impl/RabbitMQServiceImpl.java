package aj.notification_system.service.impl;

import aj.notification_system.enums.MessageStatus;
import aj.notification_system.dto.request.NotificationRequestDto;
import aj.notification_system.service.RabbitMQService;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQServiceImpl implements RabbitMQService {

    @Override
    public String postNotification(NotificationRequestDto requestDto) {
        // TODO RabbitMQ Logic

        return MessageStatus.SENT.name();
    }
}

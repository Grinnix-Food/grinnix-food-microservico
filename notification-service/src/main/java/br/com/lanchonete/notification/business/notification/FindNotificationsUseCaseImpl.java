package br.com.lanchonete.notification.business.notification;

import br.com.lanchonete.notification.core.business.notification.FindNotificationsUseCase;
import br.com.lanchonete.notification.core.persistence.notification.NotificationPersistencePort;
import br.com.lanchonete.notification.domain.notification.Notification;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindNotificationsUseCaseImpl implements FindNotificationsUseCase {

    private final NotificationPersistencePort notificationPersistencePort;

    @Override
    public List<Notification> findAll() {
        return notificationPersistencePort.findAll();
    }
}

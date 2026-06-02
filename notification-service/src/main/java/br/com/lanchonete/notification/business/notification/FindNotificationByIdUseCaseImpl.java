package br.com.lanchonete.notification.business.notification;

import br.com.lanchonete.notification.core.business.notification.FindNotificationByIdUseCase;
import br.com.lanchonete.notification.core.persistence.notification.NotificationPersistencePort;
import br.com.lanchonete.notification.domain.exceptions.notification.NotificationNotFoundException;
import br.com.lanchonete.notification.domain.notification.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindNotificationByIdUseCaseImpl implements FindNotificationByIdUseCase {

    private final NotificationPersistencePort notificationPersistencePort;

    @Override
    public Notification findById(Long id) {
        return notificationPersistencePort.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException(id));
    }
}

package br.com.lanchonete.notification.persistence.adapters;

import br.com.lanchonete.notification.core.persistence.notification.NotificationPersistencePort;
import br.com.lanchonete.notification.domain.notification.Notification;
import br.com.lanchonete.notification.persistence.mappers.NotificationPersistenceMapper;
import br.com.lanchonete.notification.persistence.repositories.NotificationRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationRepositoryAdapter implements NotificationPersistencePort {

    private final NotificationRepository notificationRepository;
    private final NotificationPersistenceMapper notificationPersistenceMapper;

    @Override
    public Notification save(Notification notification) {
        return notificationPersistenceMapper.toDomain(
                notificationRepository.save(notificationPersistenceMapper.toModel(notification))
        );
    }

    @Override
    public Optional<Notification> findById(Long id) {
        return notificationRepository.findById(id)
                .map(notificationPersistenceMapper::toDomain);
    }

    @Override
    public List<Notification> findAll() {
        return notificationRepository.findAll().stream()
                .map(notificationPersistenceMapper::toDomain)
                .toList();
    }
}

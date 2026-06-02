package br.com.lanchonete.notification.persistence.mappers;

import br.com.lanchonete.notification.domain.notification.Notification;
import br.com.lanchonete.notification.persistence.models.NotificationModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationPersistenceMapper {

    NotificationModel toModel(Notification notification);

    Notification toDomain(NotificationModel notificationModel);
}

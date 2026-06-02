package br.com.lanchonete.notification.httpresources.mappers;

import br.com.lanchonete.notification.domain.notification.Notification;
import br.com.lanchonete.notification.httpresources.dtos.NotificationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificationHttpMapper {

    @Mapping(source = "recipient", target = "email")
    NotificationResponse toResponse(Notification notification);
}

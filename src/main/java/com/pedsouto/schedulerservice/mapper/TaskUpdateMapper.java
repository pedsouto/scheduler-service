package com.pedsouto.schedulerservice.mapper;

import com.pedsouto.schedulerservice.dto.TaskDto;
import com.pedsouto.schedulerservice.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TaskUpdateMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "userEmail", ignore = true)
    @Mapping(target = "updateDate", ignore = true)
    @Mapping(target = "notificationStatus", ignore = true)
    void updateTask(TaskDto taskDto, @MappingTarget Task task);
}

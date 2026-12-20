package com.pedsouto.schedulerservice.mapper;

import com.pedsouto.schedulerservice.dto.TaskDto;
import com.pedsouto.schedulerservice.entity.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task toEntity(TaskDto dto);

    TaskDto toDto(Task task);
}

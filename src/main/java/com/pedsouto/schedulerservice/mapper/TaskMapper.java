package com.pedsouto.schedulerservice.mapper;

import com.pedsouto.schedulerservice.dto.TaskDto;
import com.pedsouto.schedulerservice.entity.Task;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task toEntity(TaskDto dto);

    TaskDto toDto(Task task);

    List<Task> toEntityList(List<TaskDto> dtos);

    List<TaskDto> toDtoList(List<Task> tasks);
}

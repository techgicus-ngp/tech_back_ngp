package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.ProjectDto.ProjectResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectResponseDto toDto(Project project);
    List<ProjectResponseDto> toDtoList(List<Project> projects);
}

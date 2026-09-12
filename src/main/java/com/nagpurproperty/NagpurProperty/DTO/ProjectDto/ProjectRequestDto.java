package com.nagpurproperty.NagpurProperty.DTO.ProjectDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.ProjectStatus;


public class ProjectRequestDto {

    private Long id;
    private String name;
    private String location;
    private ProjectStatus status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
}

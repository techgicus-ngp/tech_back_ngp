package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.ProjectDto.ProjectRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.ProjectDto.ProjectResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.ProjectStatus;
import com.nagpurproperty.NagpurProperty.Mapper.ProjectMapper;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private EngineerRepository engineerRepository;

    @Autowired
    private ProjectMapper projectMapper;
//    public Project createNewProject(Project project) {
//        return projectRepository.save(project);
//    }
public Project createNewProject(ProjectRequestDto dto) {
    Project project = new Project();
    project.setName(dto.getName());
    project.setStatus(dto.getStatus());
    project.setLocation(dto.getLocation());
    return projectRepository.save(project);
}

    public List<ProjectResponseDto> showAllProject() {
        List<Project> projects = projectRepository.findAll();
        return projectMapper.toDtoList(projects);
    }

    public ProjectResponseDto showSingleProject(Long id) {
        Project project= projectRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Project Id is not Found"+id));
        return projectMapper.toDto(project);
    }

    public Project updateProject(Long id, ProjectRequestDto projectDto) {
        Project project=projectRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Project Id is Not found"+id));

        //  project.setId(projectDto.getId());
        project.setName(projectDto.getName());
        project.setStatus(projectDto.getStatus());
        project.setLocation(projectDto.getLocation());
        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Project not found with ID: " + id));
        projectRepository.delete(project);
    }


    public Project allowedSiteSupervisor(Long engineerId, Long projectId) {
     Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new EntityNotFoundException("Supervisor with ID " + engineerId + " not found"));

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project with ID " + projectId + " not found"));

        // Add supervisor to the project
        project.getEngineers().add(engineer);
        engineer.getAllowedSite().add(project);

        engineerRepository.save(engineer);
        return projectRepository.save(project);
    }

    public Project releaseSiteSupervisor(Long engineerId, Long projectId) {
        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new EntityNotFoundException("Supervisor with ID " + engineerId + " not found"));

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project with ID " + projectId + " not found"));

        // remove supervisor to the project
        project.setEngineers(null); // Assuming `setAppUser` links the supervisor to the project, we set it to null

        // Optionally, remove the project from the supervisor's list of allowed sites
        engineer.getAllowedSite().remove(project);
        engineerRepository.save(engineer);

        // Save and return the updated project
        return projectRepository.save(project);


    }
}

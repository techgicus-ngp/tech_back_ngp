package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.ProjectDto.ProjectRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.ProjectDto.ProjectResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Service.ProjectService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api")
public class ProjectController {
    @Autowired
    private ProjectService projectService;


//    @PostMapping("/create-new-project")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<Project> createNewProject(@RequestBody Project project){
//        Project newProject= projectService.createNewProject(project);
//        return ResponseEntity.ok(newProject);
//    }

    @PostMapping("/create-new-project")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Project> createNewProject(@RequestBody ProjectRequestDto dto){
        Project newProject = projectService.createNewProject(dto);
        return ResponseEntity.ok(newProject);
    }


    @GetMapping("/show-AllProject")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee','SuperEngineer','Engineer')")
    public ResponseEntity<List<ProjectResponseDto>> showAllProject() {
        List<ProjectResponseDto> allProjects = projectService.showAllProject();
        return ResponseEntity.ok(allProjects);
    }
    @GetMapping("/show-Project")
    public ResponseEntity<List<ProjectResponseDto>> showProject() {
        List<ProjectResponseDto> allProjects = projectService.showAllProject();
        return ResponseEntity.ok(allProjects);
    }

    @GetMapping("/show-SingleProject/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer')")
    public ResponseEntity<ProjectResponseDto> showSingleProject(@PathVariable Long id){
        ProjectResponseDto singleProject=projectService.showSingleProject(id);
        return ResponseEntity.ok(singleProject);
    }
    @PutMapping("/update-project/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<Project> updateProject(@PathVariable Long id, @RequestBody ProjectRequestDto projectDto){
        Project updateProject=projectService.updateProject(id,projectDto);
        return ResponseEntity.ok(updateProject);

    }

    @DeleteMapping("/delete-project/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok("Project deleted successfully!");
    }


}

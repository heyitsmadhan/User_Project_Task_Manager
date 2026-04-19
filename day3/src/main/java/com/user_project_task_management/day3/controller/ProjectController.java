package com.user_project_task_management.day3.controller;

import com.user_project_task_management.day3.dtos.AssignUsersDTO;
import com.user_project_task_management.day3.dtos.ProjectRequestDTO;
import com.user_project_task_management.day3.dtos.ProjectResponseDTO;
import com.user_project_task_management.day3.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping("/")
    public ResponseEntity<ProjectResponseDTO>createProject(@Valid @RequestBody ProjectRequestDTO projectRequestDTO)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(projectRequestDTO));
    }

    @PostMapping("/{projectId}/")
    public ResponseEntity<Void>assignProjectsToUsers(@PathVariable Long projectId, @RequestBody AssignUsersDTO dto)
    {
        projectService.assignUsersToProjects(projectId,dto.getUserIds());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{projectId}/")
    public ResponseEntity<ProjectResponseDTO>createProject(@PathVariable Long projectId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getProject(projectId));
    }

    @GetMapping("/")
    public ResponseEntity<List<ProjectResponseDTO>>allUsers()
    {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getAllProjects());
    }


    @DeleteMapping("/{projectId}/")
    public ResponseEntity<Void>deleteProject(@PathVariable Long projectId)
    {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }
}

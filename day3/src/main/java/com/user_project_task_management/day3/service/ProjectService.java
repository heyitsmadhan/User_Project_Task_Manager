package com.user_project_task_management.day3.service;

import com.user_project_task_management.day3.dtos.ProjectRequestDTO;
import com.user_project_task_management.day3.dtos.ProjectResponseDTO;
import com.user_project_task_management.day3.entity.Project;
import com.user_project_task_management.day3.entity.User;
import com.user_project_task_management.day3.exception.ProjectNameExistsException;
import com.user_project_task_management.day3.exception.ProjectNotFoundException;
import com.user_project_task_management.day3.exception.UserNotFoundException;
import com.user_project_task_management.day3.repository.ProjectRepository;
import com.user_project_task_management.day3.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    private static final Logger logger = LoggerFactory.getLogger(ProjectService.class);

    public ProjectResponseDTO createProject(ProjectRequestDTO projectRequestDTO)
    {
        if(projectRepository.existsByProjectName(projectRequestDTO.getProjectName()))
        {
            throw new ProjectNameExistsException("project exists!");
        }
        Project project = modelMapper.map(projectRequestDTO,Project.class);
        Project savedProject = projectRepository.save(project);
        logger.info("project created");

        return modelMapper.map(savedProject,ProjectResponseDTO.class);
    }


    public void  assignUsersToProjects(Long projectId, List<Long> AssignUsersDTO)
    {
        Project project = projectRepository.findById(projectId).
                orElseThrow(
                        ()-> new ProjectNotFoundException("project not found!")
                );

        int cnt =0 ;
        for(Long eachUser: AssignUsersDTO)
        {
            try
            {
                User user = userRepository.findById(eachUser).orElseThrow(
                        ()-> new UserNotFoundException("user not found!")
                );

                if(!project.getListOfUsers().contains(user))
                {
                    project.getListOfUsers().add(user);
                }
                if(!user.getListOfProjects().contains(project))
                {
                    user.getListOfProjects().add(project);
                }
                cnt++;

            }
            catch (UserNotFoundException ue)
            {
                logger.error(ue.getMessage());
            }

            logger.info("users assigned to projects!");
            projectRepository.save(project);
        }

        //return "out of "+AssignUsersDTO.size()+" ids -> "+cnt+" ids assigned to projects!";
    }

    public ProjectResponseDTO getProject(Long projectId)
    {
        Project project = projectRepository.findById(projectId).
                orElseThrow(
                        ()-> new ProjectNotFoundException("project not found!")
                );

        return modelMapper.map(project,ProjectResponseDTO.class);
    }

    public List<ProjectResponseDTO>getAllProjects()
    {
        List<ProjectResponseDTO>resList = new ArrayList<>();
        List<Project>allProjects = projectRepository.findAll();
        for(Project eachProject:allProjects)
        {
            resList.add(modelMapper.map(eachProject,ProjectResponseDTO.class));
        }

        return resList;
    }

    public void deleteProject(Long projectId)
    {
        Project project = projectRepository.findById(projectId).
                orElseThrow(
                        ()-> new ProjectNotFoundException("project not found!")
                );
        logger.info("project deleted!");
        projectRepository.delete(project);
    }
}

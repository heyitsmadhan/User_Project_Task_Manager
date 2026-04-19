package com.user_project_task_management.day3.repository;

import com.user_project_task_management.day3.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {

    Boolean existsByProjectName(String name);
}

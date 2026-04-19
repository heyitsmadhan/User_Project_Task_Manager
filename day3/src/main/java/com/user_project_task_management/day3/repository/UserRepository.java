package com.user_project_task_management.day3.repository;

import com.user_project_task_management.day3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Boolean existsByUserEmail(String email);
    Boolean existsByUserName(String name);
    Boolean existsByUserPassword(String password);
}

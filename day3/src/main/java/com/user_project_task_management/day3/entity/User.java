package com.user_project_task_management.day3.entity;


import com.user_project_task_management.day3.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "UserTable")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId",nullable = false)
    private Long userId;

    private String userName;

    private String userEmail;

    private String userPassword;


    @Enumerated(EnumType.STRING)
    private Role userRole;

    @CreatedDate
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @ManyToMany(mappedBy = "listOfUsers")
    private Set<Project> listOfProjects = new HashSet<>();


}

package com.user_project_task_management.day3.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="ProjectTable")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    private String projectName;
    private String projectDescription;
    private LocalDateTime projectStartDate;
    private LocalDateTime projectEndDate;

    @CreatedDate
    private LocalDateTime projectCreatedAt;
    @LastModifiedDate
    private LocalDateTime projectUpdatedAt;

    @ManyToMany
    @JoinTable(name = "project_user",joinColumns = {
            @JoinColumn(name = "Project_Id",referencedColumnName = "projectId")}
,           inverseJoinColumns = {
            @JoinColumn(name="User_Id",referencedColumnName = "userId")
    }
    )
    private Set<User> listOfUsers = new HashSet<>();
}

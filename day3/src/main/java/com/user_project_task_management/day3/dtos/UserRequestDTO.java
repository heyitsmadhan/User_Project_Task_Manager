package com.user_project_task_management.day3.dtos;

import com.user_project_task_management.day3.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserRequestDTO {

    @NotNull
    private String userName;

    @Email
    @NotNull
    private String userEmail;

    @NotNull
    @Size(min = 6,message = "password must contain 6 characters")
    private String userPassword;

    @Enumerated(EnumType.STRING)
    private Role userRole;
}

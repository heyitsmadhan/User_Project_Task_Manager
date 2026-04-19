package com.user_project_task_management.day3.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {

    private int responseStatusCode;
    private String responseErrorMessage;
    private String apiURI;
}

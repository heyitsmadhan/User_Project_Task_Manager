package com.user_project_task_management.day3.exception;


public class ProjectNotFoundException extends RuntimeException{

    public ProjectNotFoundException(String msg)
    {
        super(msg);
    }
}

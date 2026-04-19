package com.user_project_task_management.day3.exception;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(String msg)
    {
        super(msg);
    }
}

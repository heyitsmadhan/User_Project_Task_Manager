package com.user_project_task_management.day3.exception;

public class UserNameExistsException extends RuntimeException{
    public UserNameExistsException(String msg)
    {
        super(msg);
    }
}

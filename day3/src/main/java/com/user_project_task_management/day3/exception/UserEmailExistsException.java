package com.user_project_task_management.day3.exception;

public class UserEmailExistsException extends RuntimeException{
    public UserEmailExistsException(String msg)
    {
        super(msg);
    }
}

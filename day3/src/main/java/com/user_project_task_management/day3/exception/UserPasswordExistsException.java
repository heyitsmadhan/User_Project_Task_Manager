package com.user_project_task_management.day3.exception;

public class UserPasswordExistsException extends RuntimeException{
    public UserPasswordExistsException(String msg)
    {
        super(msg);
    }
}

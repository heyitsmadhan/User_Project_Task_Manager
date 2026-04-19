package com.user_project_task_management.day3.exception;


public class ProjectNameExistsException extends RuntimeException{

   public ProjectNameExistsException(String msg)
   {
       super(msg);
   }
}

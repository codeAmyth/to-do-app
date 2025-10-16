package com.todoApp.to_do_app.exception;

public class NoTaskFoundException extends RuntimeException{

    Long taskId;
    String taskName;

    public NoTaskFoundException(Long taskId) {
        super("Task with Task Id: "+taskId+" is not founded");
    }

    public NoTaskFoundException(String taskName){
        super("Task with Task Name: "+taskName+" is not founded");
    }

}

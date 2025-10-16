package com.todoApp.to_do_app.exception;

public class APIException extends RuntimeException{
    public APIException() {}
    public APIException(String msg) {
        super(msg);
    }
}

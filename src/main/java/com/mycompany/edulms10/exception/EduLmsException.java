package com.mycompany.edulms10.exception;

public class EduLmsException extends Exception {

    public EduLmsException(String message) {
        super(message);
    }

    public EduLmsException(String message, Throwable cause) {
        super(message, cause);
    }
}
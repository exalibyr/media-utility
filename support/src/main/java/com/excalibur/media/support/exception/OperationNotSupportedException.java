package com.excalibur.media.support.exception;

public class OperationNotSupportedException extends RuntimeException {

    private final String action;

    public OperationNotSupportedException(String message, String action) {
        super(message);
        this.action = action;
    }

    public OperationNotSupportedException(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }

}

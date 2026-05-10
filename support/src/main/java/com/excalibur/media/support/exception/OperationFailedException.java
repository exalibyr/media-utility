package com.excalibur.media.support.exception;

public class OperationFailedException extends RuntimeException {
    OperationFailedException(String message) {
        super(message);
    }

    public OperationFailedException(Throwable cause) {
        super(cause);
    }

    OperationFailedException() {
        super();
    }

    OperationFailedException(String message, Throwable cause) {
        super(message, cause);
    }
}

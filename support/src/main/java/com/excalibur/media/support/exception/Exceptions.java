package com.excalibur.media.support.exception;

public final class Exceptions {

    private Exceptions() {}

    public static OperationFailedException operationFailed(Throwable cause, String msg, Object... args) {
        if (msg == null || msg.isBlank()) {
            return new OperationFailedException(cause);
        }
        if (args.length == 0) {
            return new OperationFailedException(msg + "\n", cause);
        }
        return new OperationFailedException(String.format(msg + "\n", args), cause);
    }

    public static OperationNotSupportedException notSupported(String action) {
        return new OperationNotSupportedException(String.format("Operation [%s] is not supported!", action));
    }

}

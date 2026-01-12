package com.example.demo.exception;

import com.example.demo.enums.ErrorCodeDescription;

public class RestException extends RuntimeException {

    private static final long serialVersionUID = 5621993860252119284L;

    private final ErrorCodeDescription errorCodeDescription;

    // No need to redefine 'message', let Throwable handle it
    public RestException() {
        super();
        this.errorCodeDescription = null;
    }

    public RestException(String message) {
        super(message);
        this.errorCodeDescription = null;
    }

    public RestException(ErrorCodeDescription errorCodeDescription) {
        super(errorCodeDescription != null ? errorCodeDescription.name() : null);
        this.errorCodeDescription = errorCodeDescription;
    }

    public RestException(ErrorCodeDescription errorCodeDescription, String message) {
        super(message);
        this.errorCodeDescription = errorCodeDescription;
    }

    public ErrorCodeDescription getErrorCodeDescription() {
        return errorCodeDescription;
    }

    @Override
    public String toString() {
        return "RestException [errorCodeDescription=" + errorCodeDescription + ", message=" + getMessage() + "]";
    }
}

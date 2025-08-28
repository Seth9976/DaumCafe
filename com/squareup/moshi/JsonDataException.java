package com.squareup.moshi;

public final class JsonDataException extends RuntimeException {
    public JsonDataException() {
    }

    public JsonDataException(String s) {
        super(s);
    }

    public JsonDataException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public JsonDataException(Throwable throwable0) {
        super(throwable0);
    }
}


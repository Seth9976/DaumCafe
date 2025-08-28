package io.reactivex.exceptions;

public final class MissingBackpressureException extends RuntimeException {
    private static final long serialVersionUID = 0x7633AFEB6FD3471EL;

    public MissingBackpressureException() {
    }

    public MissingBackpressureException(String s) {
        super(s);
    }
}


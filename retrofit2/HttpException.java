package retrofit2;

import java.util.Objects;

public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient d0 response;

    public HttpException(d0 d00) {
        super(HttpException.getMessage(d00));
        this.code = d00.code();
        this.message = d00.message();
        this.response = d00;
    }

    public int code() {
        return this.code;
    }

    private static String getMessage(d0 d00) {
        Objects.requireNonNull(d00, "response == null");
        return "HTTP " + d00.code() + " " + d00.message();
    }

    public String message() {
        return this.message;
    }

    public d0 response() {
        return this.response;
    }
}


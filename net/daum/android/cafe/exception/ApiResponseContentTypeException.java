package net.daum.android.cafe.exception;

public class ApiResponseContentTypeException extends NestedCafeException {
    private final String responseBody;

    public ApiResponseContentTypeException(String s, String s1) {
        super(s, new ExceptionType(ExceptionCode.API_RESULT_CONTENT_TYPE_EXCEPTION.name()));
        this.responseBody = s1;
    }

    public String getResponseBody() {
        return this.responseBody;
    }
}


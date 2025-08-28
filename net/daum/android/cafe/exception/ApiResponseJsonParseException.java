package net.daum.android.cafe.exception;

public class ApiResponseJsonParseException extends NestedCafeException {
    private String responseBody;

    public ApiResponseJsonParseException(String s, String s1) {
        super(s, new ExceptionType(ExceptionCode.API_RESULT_JSON_PARSE_EXCEPTION.name()));
        this.responseBody = s1;
    }

    public String getResponseBody() {
        return this.responseBody;
    }
}


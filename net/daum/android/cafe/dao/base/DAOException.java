package net.daum.android.cafe.dao.base;

import B.e;
import java.io.IOException;
import net.daum.android.cafe.exception.ExceptionCode;

public class DAOException extends RuntimeException {
    protected ExceptionCode exceptionCode;
    private String requestURL;
    private static final long serialVersionUID = 0xCAE30009387C0E94L;

    public DAOException(String s, String s1) {
        super(s1);
        this.requestURL = s;
    }

    public DAOException(String s, String s1, Throwable throwable0) {
        StringBuilder stringBuilder0 = e.y("method: ", s1, ", message: ");
        stringBuilder0.append(throwable0.getMessage());
        super(stringBuilder0.toString(), throwable0);
        this.requestURL = s;
        this.exceptionCode = this.parseExceptionCode();
    }

    public DAOException(String s, Throwable throwable0) {
        super(throwable0.getMessage(), throwable0);
        this.requestURL = s;
        this.exceptionCode = this.parseExceptionCode();
    }

    public ExceptionCode getExceptionCode() {
        return this.exceptionCode;
    }

    public String getSendRequestURL() {
        return this.requestURL;
    }

    public ExceptionCode parseCode(String s) {
        try {
            return ExceptionCode.valueOf(s);
        }
        catch(Exception unused_ex) {
            return ExceptionCode.MCAFE_INTERNAL_ERROR;
        }
    }

    // 去混淆评级： 低(20)
    private ExceptionCode parseExceptionCode() {
        return this.getCause() instanceof IOException ? ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR : this.parseCode(this.getMessage());
    }
}


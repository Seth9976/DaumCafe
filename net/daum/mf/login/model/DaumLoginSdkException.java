package net.daum.mf.login.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\'\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginSdkException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "errorCode", "Lnet/daum/mf/login/model/DaumLoginErrorCode;", "message", "", "cause", "", "(Lnet/daum/mf/login/model/DaumLoginErrorCode;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorCode", "()Lnet/daum/mf/login/model/DaumLoginErrorCode;", "daum-login-sdk-core_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginSdkException extends RuntimeException {
    private final DaumLoginErrorCode errorCode;

    public DaumLoginSdkException() {
        this(null, null, null, 7, null);
    }

    public DaumLoginSdkException(DaumLoginErrorCode daumLoginErrorCode0, String s, Throwable throwable0) {
        A.checkNotNullParameter(daumLoginErrorCode0, "errorCode");
        super(s, throwable0);
        this.errorCode = daumLoginErrorCode0;
    }

    public DaumLoginSdkException(DaumLoginErrorCode daumLoginErrorCode0, String s, Throwable throwable0, int v, s s1) {
        if((v & 1) != 0) {
            daumLoginErrorCode0 = DaumLoginErrorCode.FAILED;
        }
        if((v & 2) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            throwable0 = null;
        }
        this(daumLoginErrorCode0, s, throwable0);
    }

    public final DaumLoginErrorCode getErrorCode() {
        return this.errorCode;
    }
}


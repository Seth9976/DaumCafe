package net.daum.mf.login.model;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.TimeoutCancellationException;
import net.daum.mf.login.api.DaumLoginKakaoApi;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002\u001A\f\u0010\u0003\u001A\u00020\u0004*\u00020\u0002H\u0000¨\u0006\u0005"}, d2 = {"toDaumLoginSdkException", "Lnet/daum/mf/login/model/DaumLoginSdkException;", "", "toLoginErrorCode", "Lnet/daum/mf/login/model/DaumLoginErrorCode;", "daum-login-sdk-core_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginSdkExceptionKt {
    public static final DaumLoginSdkException toDaumLoginSdkException(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<this>");
        if(throwable0 instanceof DaumLoginSdkException) {
            return (DaumLoginSdkException)throwable0;
        }
        return throwable0 instanceof TimeoutCancellationException ? new DaumLoginSdkException(null, null, throwable0, 3, null) : new DaumLoginSdkException(DaumLoginSdkExceptionKt.toLoginErrorCode(throwable0), throwable0.getMessage(), throwable0);
    }

    public static final DaumLoginErrorCode toLoginErrorCode(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<this>");
        if(throwable0 instanceof IOException) {
            return DaumLoginErrorCode.NETWORK_ERROR;
        }
        return DaumLoginKakaoApi.INSTANCE.isInvalidTokenError(throwable0) ? DaumLoginErrorCode.INCORRECT_ACCOUNT : DaumLoginErrorCode.FAILED;
    }
}


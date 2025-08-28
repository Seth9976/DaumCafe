package ee;

import kotlin.jvm.internal.s;
import okhttp3.internal.http2.ErrorCode;

public final class a {
    public a(s s0) {
        super();
    }

    public final ErrorCode fromHttp2(int v) {
        ErrorCode[] arr_errorCode = ErrorCode.values();
        int v1 = 0;
        while(v1 < arr_errorCode.length) {
            ErrorCode errorCode0 = arr_errorCode[v1];
            if(errorCode0.getHttpCode() != v) {
                ++v1;
                continue;
            }
            return errorCode0;
        }
        return null;
    }
}


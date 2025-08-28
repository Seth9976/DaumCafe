package net.daum.android.cafe.external.retrofit;

import Mb.b;
import net.daum.android.cafe.exception.ApiResponseContentTypeException;
import net.daum.android.cafe.exception.ApiResponseJsonParseException;
import net.daum.android.cafe.exception.NestedCafeException;

public final class c {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void sendErrorLog(Throwable throwable0) {
        if(throwable0 instanceof ApiResponseJsonParseException) {
            b.sendError("JSON_PARSE_ERROR", "ANDROID_CAFE", ((ApiResponseJsonParseException)throwable0).getSendRequestURL(), "");
            return;
        }
        if(throwable0 instanceof ApiResponseContentTypeException) {
            b.sendError("CONTENT_TYPE_ERROR", "ANDROID_CAFE", ((ApiResponseContentTypeException)throwable0).getSendRequestURL(), "");
            return;
        }
        if(throwable0 instanceof NestedCafeException) {
            b.sendError(((NestedCafeException)throwable0));
        }
    }
}


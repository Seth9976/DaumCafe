package com.kakao.emoticon.net;

import kotlin.jvm.internal.A;
import retrofit2.HttpException;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final b createErrorFromException(Exception exception0) {
        A.checkNotNullParameter(exception0, "e");
        if(exception0 instanceof HttpException) {
            int v = ((HttpException)exception0).code();
            String s = ((HttpException)exception0).message();
            A.checkNotNullExpressionValue(s, "e.message()");
            return new b(v, s);
        }
        return new b(-600, "");
    }
}


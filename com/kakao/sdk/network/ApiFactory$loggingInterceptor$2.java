package com.kakao.sdk.network;

import U7.a;
import com.kakao.sdk.common.util.SdkLog;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import me.d;
import okhttp3.logging.HttpLoggingInterceptor.Level;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lme/d;", "invoke", "()Lme/d;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class ApiFactory.loggingInterceptor.2 extends Lambda implements a {
    public static final ApiFactory.loggingInterceptor.2 INSTANCE;

    static {
        ApiFactory.loggingInterceptor.2.INSTANCE = new ApiFactory.loggingInterceptor.2();
    }

    public ApiFactory.loggingInterceptor.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final d invoke() {
        d d0 = new d(new com.kakao.sdk.network.a());  // 初始化器: Ljava/lang/Object;-><init>()V
        d0.level(HttpLoggingInterceptor.Level.HEADERS);
        return d0;
    }

    private static final void invoke$lambda-0(String s) {
        A.checkNotNullParameter(s, "message");
        SdkLog.Companion.i(s);
    }
}


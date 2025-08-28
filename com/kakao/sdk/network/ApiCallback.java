package com.kakao.sdk.network;

import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.common.util.SdkLog;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.H0;
import retrofit2.HttpException;
import retrofit2.d0;
import retrofit2.h;
import retrofit2.k;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0019B\u0011\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000B\u001A\u00020\n2\b\u0010\u0007\u001A\u0004\u0018\u00018\u00002\b\u0010\t\u001A\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000B\u0010\fJ%\u0010\u0010\u001A\u00020\n2\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000F\u001A\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001A\u00020\n2\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018¨\u0006\u001A"}, d2 = {"Lcom/kakao/sdk/network/ApiCallback;", "T", "Lretrofit2/k;", "", "logging", "<init>", "(Z)V", "model", "", "error", "Lkotlin/L;", "onComplete", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lretrofit2/h;", "call", "t", "onFailure", "(Lretrofit2/h;Ljava/lang/Throwable;)V", "Lretrofit2/d0;", "response", "onResponse", "(Lretrofit2/h;Lretrofit2/d0;)V", "Z", "getLogging", "()Z", "Companion", "network_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public abstract class ApiCallback implements k {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/kakao/sdk/network/ApiCallback$Companion;", "", "()V", "translateError", "", "t", "network_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Throwable translateError(Throwable throwable0) {
            A.checkNotNullParameter(throwable0, "t");
            try {
                if(throwable0 instanceof HttpException) {
                    d0 d00 = ((HttpException)throwable0).response();
                    Object object0 = null;
                    if(d00 != null) {
                        H0 h00 = d00.errorBody();
                        if(h00 != null) {
                            object0 = h00.string();
                        }
                    }
                    A.checkNotNull(object0);
                    ApiErrorResponse apiErrorResponse0 = (ApiErrorResponse)KakaoJson.INSTANCE.fromJson(((String)object0), ApiErrorResponse.class);
                    ApiErrorCause apiErrorCause0 = (ApiErrorCause)KakaoJson.INSTANCE.fromJson(String.valueOf(apiErrorResponse0.getCode()), ApiErrorCause.class);
                    if(apiErrorCause0 == null) {
                        apiErrorCause0 = ApiErrorCause.Unknown;
                    }
                    return new ApiError(((HttpException)throwable0).code(), apiErrorCause0, apiErrorResponse0);
                }
                return ExceptionWrapperKt.getOrigin(throwable0);
            }
            catch(Throwable throwable1) {
            }
            return throwable1;
        }
    }

    public static final Companion Companion;
    private final boolean logging;

    static {
        ApiCallback.Companion = new Companion(null);
    }

    public ApiCallback() {
        this(false, 1, null);
    }

    public ApiCallback(boolean z) {
        super();
        this.logging = z;
    }

    public ApiCallback(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        this(z);
    }

    public final boolean getLogging() {
        return this.logging;
    }

    public abstract void onComplete(Object arg1, Throwable arg2);

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        A.checkNotNullParameter(h0, "call");
        A.checkNotNullParameter(throwable0, "t");
        Throwable throwable1 = ExceptionWrapperKt.getOrigin(throwable0);
        if(this.getLogging()) {
            SdkLog.Companion.e(throwable1);
        }
        this.onComplete(null, throwable1);
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        A.checkNotNullParameter(h0, "call");
        A.checkNotNullParameter(d00, "response");
        Object object0 = d00.body();
        if(object0 != null) {
            if(this.logging) {
                SdkLog.Companion.i(object0);
            }
            this.onComplete(object0, null);
            return;
        }
        HttpException httpException0 = new HttpException(d00);
        this.onFailure(h0, ApiCallback.Companion.translateError(httpException0));
    }
}


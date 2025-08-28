package com.kakao.sdk.partner.user.network;

import U7.l;
import ce.i;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.network.ExceptionWrapper;
import com.kakao.sdk.partner.user.UserApiClientKt;
import com.kakao.sdk.user.UserApiClient;
import java.util.concurrent.CountDownLatch;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.j0;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/partner/user/network/RequiredAgeVerificationInterceptor;", "Lokhttp3/h0;", "Lcom/kakao/sdk/common/model/ApplicationContextInfo;", "contextInfo", "<init>", "(Lcom/kakao/sdk/common/model/ApplicationContextInfo;)V", "Lokhttp3/e0;", "chain", "Lokhttp3/D0;", "intercept", "(Lokhttp3/e0;)Lokhttp3/D0;", "Lcom/kakao/sdk/common/model/ApplicationContextInfo;", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class RequiredAgeVerificationInterceptor implements h0 {
    private final ApplicationContextInfo contextInfo;

    public RequiredAgeVerificationInterceptor() {
        this(null, 1, null);
    }

    public RequiredAgeVerificationInterceptor(ApplicationContextInfo applicationContextInfo0) {
        A.checkNotNullParameter(applicationContextInfo0, "contextInfo");
        super();
        this.contextInfo = applicationContextInfo0;
    }

    public RequiredAgeVerificationInterceptor(ApplicationContextInfo applicationContextInfo0, int v, s s0) {
        if((v & 1) != 0) {
            applicationContextInfo0 = KakaoSdk.INSTANCE.getApplicationContextInfo();
        }
        this(applicationContextInfo0);
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        H0 h01;
        A.checkNotNullParameter(e00, "chain");
        D0 d00 = ((i)e00).proceed(((i)e00).request());
        H0 h00 = d00.body();
        ApiErrorCause apiErrorCause0 = null;
        String s = h00 == null ? null : h00.string();
        C0 c00 = d00.newBuilder();
        if(s == null) {
            h01 = null;
        }
        else {
            j0 j00 = h00.contentType();
            h01 = H0.Companion.create(s, j00);
        }
        D0 d01 = c00.body(h01).build();
        if(s != null) {
            j0 j01 = h00.contentType();
            H0.Companion.create(s, j01);
        }
        if(!d01.isSuccessful()) {
            ApiErrorResponse apiErrorResponse0 = s == null ? null : ((ApiErrorResponse)KakaoJson.INSTANCE.fromJson(s, ApiErrorResponse.class));
            if(apiErrorResponse0 != null) {
                apiErrorCause0 = (ApiErrorCause)KakaoJson.INSTANCE.fromJson(String.valueOf(apiErrorResponse0.getCode()), ApiErrorCause.class);
            }
            if(apiErrorCause0 != null && new ApiError(d01.code(), apiErrorCause0, apiErrorResponse0).getReason() == ApiErrorCause.RequiredAgeVerification) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                CountDownLatch countDownLatch0 = new CountDownLatch(1);
                UserApiClient userApiClient0 = UserApiClient.Companion.getInstance();
                com.kakao.sdk.partner.user.network.RequiredAgeVerificationInterceptor.intercept.1.1 requiredAgeVerificationInterceptor$intercept$1$10 = new l(countDownLatch0) {
                    final Ref.ObjectRef $err;
                    final CountDownLatch $latch;

                    {
                        this.$err = ref$ObjectRef0;
                        this.$latch = countDownLatch0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        this.$err.element = throwable0;
                        this.$latch.countDown();
                    }
                };
                UserApiClientKt.verifyAge$default(userApiClient0, this.contextInfo.getApplicationContext(), null, null, null, null, null, requiredAgeVerificationInterceptor$intercept$1$10, 62, null);
                countDownLatch0.await();
                Throwable throwable0 = (Throwable)ref$ObjectRef0.element;
                if(throwable0 != null) {
                    throw new ExceptionWrapper(throwable0);
                }
                return ((i)e00).proceed(d01.request());
            }
        }
        return d01;
    }
}


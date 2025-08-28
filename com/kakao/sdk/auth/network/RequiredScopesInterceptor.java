package com.kakao.sdk.auth.network;

import U7.p;
import ce.i;
import com.kakao.sdk.auth.AuthApiClient;
import com.kakao.sdk.auth.AuthCodeClient;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.network.ExceptionWrapper;
import java.util.List;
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

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/auth/network/RequiredScopesInterceptor;", "Lokhttp3/h0;", "Lcom/kakao/sdk/common/model/ApplicationContextInfo;", "contextInfo", "<init>", "(Lcom/kakao/sdk/common/model/ApplicationContextInfo;)V", "Lokhttp3/e0;", "chain", "Lokhttp3/D0;", "intercept", "(Lokhttp3/e0;)Lokhttp3/D0;", "Lcom/kakao/sdk/common/model/ApplicationContextInfo;", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class RequiredScopesInterceptor implements h0 {
    private final ApplicationContextInfo contextInfo;

    public RequiredScopesInterceptor() {
        this(null, 1, null);
    }

    public RequiredScopesInterceptor(ApplicationContextInfo applicationContextInfo0) {
        A.checkNotNullParameter(applicationContextInfo0, "contextInfo");
        super();
        this.contextInfo = applicationContextInfo0;
    }

    public RequiredScopesInterceptor(ApplicationContextInfo applicationContextInfo0, int v, s s0) {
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
        D0 d01 = null;
        String s = h00 == null ? null : h00.string();
        C0 c00 = d00.newBuilder();
        if(s == null) {
            h01 = null;
        }
        else {
            j0 j00 = h00.contentType();
            h01 = H0.Companion.create(s, j00);
        }
        D0 d02 = c00.body(h01).build();
        if(s != null) {
            j0 j01 = h00.contentType();
            H0.Companion.create(s, j01);
        }
        if(!d02.isSuccessful()) {
            ApiErrorResponse apiErrorResponse0 = s == null ? null : ((ApiErrorResponse)KakaoJson.INSTANCE.fromJson(s, ApiErrorResponse.class));
            ApiErrorCause apiErrorCause0 = apiErrorResponse0 == null ? null : ((ApiErrorCause)KakaoJson.INSTANCE.fromJson(String.valueOf(apiErrorResponse0.getCode()), ApiErrorCause.class));
            if(apiErrorCause0 != null) {
                ApiError apiError0 = new ApiError(d02.code(), apiErrorCause0, apiErrorResponse0);
                List list0 = apiError0.getResponse().getRequiredScopes();
                if(apiError0.getReason() != ApiErrorCause.InsufficientScope) {
                    return d02;
                }
                if(list0 != null && !list0.isEmpty()) {
                    Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                    Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
                    CountDownLatch countDownLatch0 = new CountDownLatch(1);
                    AuthApiClient.Companion.getInstance().agt(new p(countDownLatch0, this, list0, ref$ObjectRef0) {
                        final Ref.ObjectRef $err;
                        final CountDownLatch $latch;
                        final List $requiredScopes;
                        final Ref.ObjectRef $token;

                        {
                            this.$err = ref$ObjectRef0;
                            this.$latch = countDownLatch0;
                            RequiredScopesInterceptor.this = requiredScopesInterceptor0;
                            this.$requiredScopes = list0;
                            this.$token = ref$ObjectRef1;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((String)object0), ((Throwable)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke(String s, Throwable throwable0) {
                            if(throwable0 != null) {
                                this.$err.element = throwable0;
                                this.$latch.countDown();
                                return;
                            }
                            String s1 = AuthCodeClient.Companion.codeVerifier();
                            AuthCodeClient authCodeClient0 = AuthCodeClient.Companion.getInstance();
                            com.kakao.sdk.auth.network.RequiredScopesInterceptor.intercept.1.1.1 requiredScopesInterceptor$intercept$1$1$10 = new p(this.$latch, s1, this.$token) {
                                final String $codeVerifier;
                                final Ref.ObjectRef $err;
                                final CountDownLatch $latch;
                                final Ref.ObjectRef $token;

                                {
                                    this.$err = ref$ObjectRef0;
                                    this.$latch = countDownLatch0;
                                    this.$codeVerifier = s;
                                    this.$token = ref$ObjectRef1;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((String)object0), ((Throwable)object1));
                                    return L.INSTANCE;
                                }

                                public final void invoke(String s, Throwable throwable0) {
                                    if(throwable0 != null) {
                                        this.$err.element = throwable0;
                                        this.$latch.countDown();
                                        return;
                                    }
                                    AuthApiClient authApiClient0 = AuthApiClient.Companion.getInstance();
                                    A.checkNotNull(s);
                                    com.kakao.sdk.auth.network.RequiredScopesInterceptor.intercept.1.1.1.1 requiredScopesInterceptor$intercept$1$1$1$10 = new p(this.$err, this.$latch) {
                                        final Ref.ObjectRef $err;
                                        final CountDownLatch $latch;
                                        final Ref.ObjectRef $token;

                                        {
                                            this.$token = ref$ObjectRef0;
                                            this.$err = ref$ObjectRef1;
                                            this.$latch = countDownLatch0;
                                            super(2);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            this.invoke(((OAuthToken)object0), ((Throwable)object1));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                                            this.$token.element = oAuthToken0;
                                            this.$err.element = throwable0;
                                            this.$latch.countDown();
                                        }
                                    };
                                    authApiClient0.issueAccessToken(s, this.$codeVerifier, requiredScopesInterceptor$intercept$1$1$1$10);
                                }
                            };
                            AuthCodeClient.authorizeWithKakaoAccount$default(authCodeClient0, RequiredScopesInterceptor.this.contextInfo.getApplicationContext(), null, this.$requiredScopes, null, s, null, null, null, s1, null, null, null, requiredScopesInterceptor$intercept$1$1$10, 0xEEA, null);
                        }
                    });
                    countDownLatch0.await();
                    OAuthToken oAuthToken0 = (OAuthToken)ref$ObjectRef0.element;
                    if(oAuthToken0 != null) {
                        String s1 = oAuthToken0.getAccessToken();
                        if(s1 != null) {
                            d01 = ((i)e00).proceed(AccessTokenInterceptorKt.withAccessToken(d02.request(), s1));
                        }
                    }
                    if(d01 != null) {
                        return d01;
                    }
                    Object object0 = ref$ObjectRef1.element;
                    A.checkNotNull(object0);
                    throw new ExceptionWrapper(((Throwable)object0));
                }
                ApiErrorResponse apiErrorResponse1 = new ApiErrorResponse(ApiErrorCause.Unknown.getErrorCode(), "requiredScopes not exist", null, apiError0.getResponse().getRequiredScopes(), apiError0.getResponse().getAllowedScopes(), 4, null);
                throw new ExceptionWrapper(new ApiError(apiError0.getStatusCode(), ApiErrorCause.Unknown, apiErrorResponse1));
            }
        }
        return d02;
    }
}


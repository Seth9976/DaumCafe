package net.daum.mf.login.api;

import O7.f;
import U7.l;
import U7.p;
import android.app.Activity;
import com.kakao.sdk.auth.AuthApiClient.Companion;
import com.kakao.sdk.auth.AuthApiClient;
import com.kakao.sdk.auth.TokenManagerProvider;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.auth.model.Prompt;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.common.model.KakaoSdkError;
import com.kakao.sdk.partner.user.UserApiClientKt;
import com.kakao.sdk.user.UserApiClient;
import com.kakao.sdk.user.model.AccessTokenInfo;
import java.util.Date;
import kotlin.L;
import kotlin.Result;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.o;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class DaumLoginKakaoApi {
    public static final DaumLoginKakaoApi INSTANCE;

    static {
        DaumLoginKakaoApi.INSTANCE = new DaumLoginKakaoApi();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Object accessTokenInfo-IoAF18A(d d0) {
        net.daum.mf.login.api.DaumLoginKakaoApi.accessTokenInfo.1 daumLoginKakaoApi$accessTokenInfo$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginKakaoApi.accessTokenInfo.1) {
            daumLoginKakaoApi$accessTokenInfo$10 = (net.daum.mf.login.api.DaumLoginKakaoApi.accessTokenInfo.1)d0;
            int v = daumLoginKakaoApi$accessTokenInfo$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginKakaoApi$accessTokenInfo$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginKakaoApi.this.accessTokenInfo-IoAF18A(this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginKakaoApi$accessTokenInfo$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginKakaoApi$accessTokenInfo$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginKakaoApi.this.accessTokenInfo-IoAF18A(this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginKakaoApi$accessTokenInfo$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginKakaoApi$accessTokenInfo$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginKakaoApi$accessTokenInfo$10.label = 1;
                o o0 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(daumLoginKakaoApi$accessTokenInfo$10));
                if(AuthApiClient.Companion.getInstance().hasToken()) {
                    UserApiClient.Companion.getInstance().accessTokenInfo(new p() {
                        final d $continuation;

                        {
                            this.$continuation = d0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((AccessTokenInfo)object0), ((Throwable)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke(AccessTokenInfo accessTokenInfo0, Throwable throwable0) {
                            if(throwable0 != null) {
                                Object object0 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(throwable0))));
                                this.$continuation.resumeWith(object0);
                                return;
                            }
                            if(accessTokenInfo0 != null) {
                                Object object1 = Result.constructor-impl(Result.box-impl(accessTokenInfo0));
                                this.$continuation.resumeWith(object1);
                                return;
                            }
                            Object object2 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null)))));
                            this.$continuation.resumeWith(object2);
                        }
                    });
                }
                else {
                    o0.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null))))));
                }
                object0 = o0.getOrThrow();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(daumLoginKakaoApi$accessTokenInfo$10);
                }
                return object0 == object1 ? object1 : ((Result)object0).unbox-impl();
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final String getAccessToken(Date date0) {
        A.checkNotNullParameter(date0, "date");
        OAuthToken oAuthToken0 = TokenManagerProvider.Companion.getInstance().getManager().getToken();
        return oAuthToken0 == null || date0.compareTo(oAuthToken0.getAccessTokenExpiresAt()) >= 0 ? null : oAuthToken0.getAccessToken();
    }

    public static String getAccessToken$default(DaumLoginKakaoApi daumLoginKakaoApi0, Date date0, int v, Object object0) {
        if((v & 1) != 0) {
            date0 = new Date();
        }
        return daumLoginKakaoApi0.getAccessToken(date0);
    }

    public final boolean isInvalidTokenError(Throwable throwable0) {
        KakaoSdkError kakaoSdkError0 = throwable0 instanceof KakaoSdkError ? ((KakaoSdkError)throwable0) : null;
        return kakaoSdkError0 != null && kakaoSdkError0.isInvalidTokenError();
    }

    public final boolean isKakaoLoginCanceled(Throwable throwable0) {
        ClientErrorCause clientErrorCause0 = null;
        ClientError clientError0 = throwable0 instanceof ClientError ? ((ClientError)throwable0) : null;
        if(clientError0 != null) {
            clientErrorCause0 = clientError0.getReason();
        }
        return clientErrorCause0 == ClientErrorCause.Cancelled;
    }

    public final Object login-0E7RQCE(Activity activity0, String s, d d0) {
        net.daum.mf.login.api.DaumLoginKakaoApi.login.1 daumLoginKakaoApi$login$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginKakaoApi.login.1) {
            daumLoginKakaoApi$login$10 = (net.daum.mf.login.api.DaumLoginKakaoApi.login.1)d0;
            int v = daumLoginKakaoApi$login$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginKakaoApi$login$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginKakaoApi.this.login-0E7RQCE(null, null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginKakaoApi$login$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginKakaoApi$login$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginKakaoApi.this.login-0E7RQCE(null, null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginKakaoApi$login$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginKakaoApi$login$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginKakaoApi$login$10.L$0 = activity0;
                daumLoginKakaoApi$login$10.L$1 = s;
                daumLoginKakaoApi$login$10.label = 1;
                o o0 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(daumLoginKakaoApi$login$10));
                UserApiClientKt.loginWithKakaoAccount$default(UserApiClient.Companion.getInstance(), activity0, f0.listOf(Prompt.SELECT_ACCOUNT), s, null, null, null, null, O7.a.boxBoolean(true), new p() {
                    final d $continuation;

                    {
                        this.$continuation = d0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((OAuthToken)object0), ((Throwable)object1));
                        return L.INSTANCE;
                    }

                    public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                        Object object0;
                        d d0 = this.$continuation;
                        if(throwable0 != null) {
                            object0 = Result.constructor-impl(r.createFailure(throwable0));
                        }
                        else if(oAuthToken0 == null) {
                            object0 = Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null)));
                        }
                        else {
                            object0 = oAuthToken0;
                        }
                        d0.resumeWith(Result.constructor-impl(Result.box-impl(object0)));
                    }
                }, 120, null);
                object0 = o0.getOrThrow();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(daumLoginKakaoApi$login$10);
                }
                return object0 == object1 ? object1 : ((Result)object0).unbox-impl();
            }
            case 1: {
                String s1 = (String)daumLoginKakaoApi$login$10.L$1;
                Activity activity1 = (Activity)daumLoginKakaoApi$login$10.L$0;
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static Object login-0E7RQCE$default(DaumLoginKakaoApi daumLoginKakaoApi0, Activity activity0, String s, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            s = null;
        }
        return daumLoginKakaoApi0.login-0E7RQCE(activity0, s, d0);
    }

    public final Object logout-IoAF18A(d d0) {
        net.daum.mf.login.api.DaumLoginKakaoApi.logout.1 daumLoginKakaoApi$logout$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginKakaoApi.logout.1) {
            daumLoginKakaoApi$logout$10 = (net.daum.mf.login.api.DaumLoginKakaoApi.logout.1)d0;
            int v = daumLoginKakaoApi$logout$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginKakaoApi$logout$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginKakaoApi.this.logout-IoAF18A(this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginKakaoApi$logout$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginKakaoApi$logout$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginKakaoApi.this.logout-IoAF18A(this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginKakaoApi$logout$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginKakaoApi$logout$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginKakaoApi$logout$10.label = 1;
                o o0 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(daumLoginKakaoApi$logout$10));
                UserApiClient.Companion.getInstance().logout(new l() {
                    final d $continuation;

                    {
                        this.$continuation = d0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        if(throwable0 != null) {
                            Object object0 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(throwable0))));
                            this.$continuation.resumeWith(object0);
                            return;
                        }
                        Object object1 = Result.constructor-impl(Result.box-impl(L.INSTANCE));
                        this.$continuation.resumeWith(object1);
                    }
                });
                object0 = o0.getOrThrow();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(daumLoginKakaoApi$logout$10);
                }
                return object0 == object1 ? object1 : ((Result)object0).unbox-impl();
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object refreshToken-IoAF18A(d d0) {
        net.daum.mf.login.api.DaumLoginKakaoApi.refreshToken.1 daumLoginKakaoApi$refreshToken$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginKakaoApi.refreshToken.1) {
            daumLoginKakaoApi$refreshToken$10 = (net.daum.mf.login.api.DaumLoginKakaoApi.refreshToken.1)d0;
            int v = daumLoginKakaoApi$refreshToken$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginKakaoApi$refreshToken$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginKakaoApi.this.refreshToken-IoAF18A(this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginKakaoApi$refreshToken$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginKakaoApi$refreshToken$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginKakaoApi.this.refreshToken-IoAF18A(this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginKakaoApi$refreshToken$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginKakaoApi$refreshToken$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginKakaoApi$refreshToken$10.label = 1;
                o o0 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(daumLoginKakaoApi$refreshToken$10));
                Companion authApiClient$Companion0 = AuthApiClient.Companion;
                if(authApiClient$Companion0.getInstance().hasToken()) {
                    AuthApiClient.refreshToken$default(authApiClient$Companion0.getInstance(), null, new p() {
                        final d $continuation;

                        {
                            this.$continuation = d0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((OAuthToken)object0), ((Throwable)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                            if(throwable0 != null) {
                                Object object0 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(throwable0))));
                                this.$continuation.resumeWith(object0);
                                return;
                            }
                            if(oAuthToken0 != null) {
                                Object object1 = Result.constructor-impl(Result.box-impl(oAuthToken0));
                                this.$continuation.resumeWith(object1);
                                return;
                            }
                            Object object2 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null)))));
                            this.$continuation.resumeWith(object2);
                        }
                    }, 1, null);
                }
                else {
                    o0.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null))))));
                }
                object0 = o0.getOrThrow();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(daumLoginKakaoApi$refreshToken$10);
                }
                return object0 == object1 ? object1 : ((Result)object0).unbox-impl();
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object refreshToken-gIAlu-s(OAuthToken oAuthToken0, d d0) {
        net.daum.mf.login.api.DaumLoginKakaoApi.refreshToken.3 daumLoginKakaoApi$refreshToken$30;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginKakaoApi.refreshToken.3) {
            daumLoginKakaoApi$refreshToken$30 = (net.daum.mf.login.api.DaumLoginKakaoApi.refreshToken.3)d0;
            int v = daumLoginKakaoApi$refreshToken$30.label;
            if((v & 0x80000000) == 0) {
                daumLoginKakaoApi$refreshToken$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginKakaoApi.this.refreshToken-gIAlu-s(null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginKakaoApi$refreshToken$30.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginKakaoApi$refreshToken$30 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginKakaoApi.this.refreshToken-gIAlu-s(null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginKakaoApi$refreshToken$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginKakaoApi$refreshToken$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginKakaoApi$refreshToken$30.L$0 = oAuthToken0;
                daumLoginKakaoApi$refreshToken$30.label = 1;
                o o0 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(daumLoginKakaoApi$refreshToken$30));
                AuthApiClient.Companion.getInstance().refreshToken(oAuthToken0, new p() {
                    final d $continuation;

                    {
                        this.$continuation = d0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((OAuthToken)object0), ((Throwable)object1));
                        return L.INSTANCE;
                    }

                    public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                        if(throwable0 != null) {
                            Object object0 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(throwable0))));
                            this.$continuation.resumeWith(object0);
                            return;
                        }
                        if(oAuthToken0 != null) {
                            Object object1 = Result.constructor-impl(Result.box-impl(oAuthToken0));
                            this.$continuation.resumeWith(object1);
                            return;
                        }
                        Object object2 = Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null)))));
                        this.$continuation.resumeWith(object2);
                    }
                });
                object0 = o0.getOrThrow();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(daumLoginKakaoApi$refreshToken$30);
                }
                return object0 == object1 ? object1 : ((Result)object0).unbox-impl();
            }
            case 1: {
                OAuthToken oAuthToken1 = (OAuthToken)daumLoginKakaoApi$refreshToken$30.L$0;
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object unifyDaum-gIAlu-s(Activity activity0, d d0) {
        net.daum.mf.login.api.DaumLoginKakaoApi.unifyDaum.1 daumLoginKakaoApi$unifyDaum$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginKakaoApi.unifyDaum.1) {
            daumLoginKakaoApi$unifyDaum$10 = (net.daum.mf.login.api.DaumLoginKakaoApi.unifyDaum.1)d0;
            int v = daumLoginKakaoApi$unifyDaum$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginKakaoApi$unifyDaum$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginKakaoApi.this.unifyDaum-gIAlu-s(null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginKakaoApi$unifyDaum$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginKakaoApi$unifyDaum$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginKakaoApi.this = daumLoginKakaoApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginKakaoApi.this.unifyDaum-gIAlu-s(null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginKakaoApi$unifyDaum$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginKakaoApi$unifyDaum$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginKakaoApi$unifyDaum$10.L$0 = activity0;
                daumLoginKakaoApi$unifyDaum$10.label = 1;
                o o0 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(daumLoginKakaoApi$unifyDaum$10));
                UserApiClientKt.loginWithKakaoAccount$default(UserApiClient.Companion.getInstance(), activity0, h0.listOf(new Prompt[]{Prompt.LOGIN, Prompt.UNIFY_DAUM}), null, null, null, null, O7.a.boxBoolean(true), O7.a.boxBoolean(true), new p() {
                    final d $continuation;

                    {
                        this.$continuation = d0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((OAuthToken)object0), ((Throwable)object1));
                        return L.INSTANCE;
                    }

                    public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                        Object object0;
                        d d0 = this.$continuation;
                        if(throwable0 != null) {
                            object0 = Result.constructor-impl(r.createFailure(throwable0));
                        }
                        else if(oAuthToken0 == null) {
                            object0 = Result.constructor-impl(r.createFailure(new ClientError(ClientErrorCause.Unknown, null, 2, null)));
                        }
                        else {
                            object0 = oAuthToken0;
                        }
                        d0.resumeWith(Result.constructor-impl(Result.box-impl(object0)));
                    }
                }, 60, null);
                object0 = o0.getOrThrow();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(daumLoginKakaoApi$unifyDaum$10);
                }
                return object0 == object1 ? object1 : ((Result)object0).unbox-impl();
            }
            case 1: {
                Activity activity1 = (Activity)daumLoginKakaoApi$unifyDaum$10.L$0;
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


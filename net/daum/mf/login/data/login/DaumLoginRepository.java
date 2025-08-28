package net.daum.mf.login.data.login;

import U7.p;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.user.model.AccessTokenInfo;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.mf.login.api.DaumLoginKakaoApi;
import net.daum.mf.login.api.DaumLoginWebApi;
import net.daum.mf.login.c;
import net.daum.mf.login.data.account.DaumLoginAccountRepository;
import net.daum.mf.login.model.DaumLoginAccount;
import net.daum.mf.login.model.DaumLoginAccountKt;
import net.daum.mf.login.model.DaumLoginErrorCode;
import net.daum.mf.login.model.DaumLoginMailCreationResult;
import net.daum.mf.login.model.DaumLoginResult;
import net.daum.mf.login.model.DaumLoginSdkException;
import net.daum.mf.login.model.DaumLoginSdkExceptionKt;
import net.daum.mf.login.model.DaumLoginState.Init;
import net.daum.mf.login.model.DaumLoginState.Result.Login;
import net.daum.mf.login.model.DaumLoginState.Result.Logout.Temporary;
import net.daum.mf.login.model.DaumLoginState.Result.Logout;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;

public final class DaumLoginRepository {
    public static final DaumLoginRepository INSTANCE;

    static {
        DaumLoginRepository.INSTANCE = new DaumLoginRepository();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Object backgroundLogin-IoAF18A(d d0) {
        Object object7;
        Object object6;
        DaumLoginAccount daumLoginAccount4;
        DaumLoginAccount daumLoginAccount3;
        DaumLoginSdkException daumLoginSdkException1;
        DaumLoginSdkException daumLoginSdkException0;
        Object object5;
        Object object4;
        DaumLoginAccount daumLoginAccount2;
        Object object3;
        DaumLoginAccount daumLoginAccount1;
        Object object2;
        DaumLoginAccount daumLoginAccount0;
        net.daum.mf.login.data.login.DaumLoginRepository.backgroundLogin.1 daumLoginRepository$backgroundLogin$10;
        if(d0 instanceof net.daum.mf.login.data.login.DaumLoginRepository.backgroundLogin.1) {
            daumLoginRepository$backgroundLogin$10 = (net.daum.mf.login.data.login.DaumLoginRepository.backgroundLogin.1)d0;
            int v = daumLoginRepository$backgroundLogin$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepository$backgroundLogin$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        DaumLoginRepository.this = daumLoginRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginRepository.this.backgroundLogin-IoAF18A(this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginRepository$backgroundLogin$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepository$backgroundLogin$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    DaumLoginRepository.this = daumLoginRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginRepository.this.backgroundLogin-IoAF18A(this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginRepository$backgroundLogin$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepository$backgroundLogin$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginRepository$backgroundLogin$10.L$0 = this;
                daumLoginRepository$backgroundLogin$10.label = 1;
                object0 = DaumLoginAccountRepository.INSTANCE.getLastLoginAccount(daumLoginRepository$backgroundLogin$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_21;
            }
            case 1: {
                DaumLoginRepository daumLoginRepository0 = (DaumLoginRepository)daumLoginRepository$backgroundLogin$10.L$0;
                r.throwOnFailure(object0);
            label_21:
                daumLoginAccount0 = (DaumLoginAccount)object0;
                if(daumLoginAccount0 == null) {
                    net.daum.mf.login.data.login.a.setLogoutCompletely$default(net.daum.mf.login.data.login.a.INSTANCE, null, 1, null);
                    return Result.constructor-impl(r.createFailure(new DaumLoginSdkException(null, null, null, 7, null)));
                }
                try {
                    DaumLoginState daumLoginState0 = (DaumLoginState)net.daum.mf.login.data.login.a.INSTANCE.getLoginStateFlow().getValue();
                    net.daum.mf.login.data.login.a.INSTANCE.setInProgress(daumLoginAccount0);
                    if(DaumLoginStateKt.isLogin(daumLoginState0)) {
                        DaumLoginWebApi daumLoginWebApi0 = c.getDaumLoginWebApi();
                        daumLoginRepository$backgroundLogin$10.L$0 = daumLoginAccount0;
                        daumLoginRepository$backgroundLogin$10.label = 2;
                        object2 = daumLoginWebApi0.performLogout(daumLoginRepository$backgroundLogin$10);
                        if(object2 == object1) {
                            return object1;
                        }
                        daumLoginAccount1 = daumLoginAccount0;
                        object0 = object2;
                        goto label_39;
                    }
                    goto label_42;
                }
                catch(Throwable throwable0) {
                    daumLoginAccount2 = daumLoginAccount0;
                    throwable1 = throwable0;
                    goto label_126;
                }
                return object1;
            }
            case 2: {
                daumLoginAccount1 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_39:
                    if(!((Boolean)object0).booleanValue()) {
                        net.daum.mf.login.util.c.INSTANCE.expireLoginCookies();
                    }
                    daumLoginAccount0 = daumLoginAccount1;
                }
                catch(Throwable throwable1) {
                    daumLoginAccount2 = daumLoginAccount1;
                    goto label_126;
                }
                try {
                label_42:
                    daumLoginRepository$backgroundLogin$10.L$0 = daumLoginAccount0;
                    daumLoginRepository$backgroundLogin$10.label = 3;
                    object3 = DaumLoginKakaoApi.INSTANCE.accessTokenInfo-IoAF18A(daumLoginRepository$backgroundLogin$10);
                }
                catch(Throwable throwable0) {
                    daumLoginAccount2 = daumLoginAccount0;
                    throwable1 = throwable0;
                    goto label_126;
                }
                if(object3 == object1) {
                    return object1;
                }
                daumLoginAccount1 = daumLoginAccount0;
                object4 = object3;
                goto label_58;
            }
            case 3: {
                daumLoginAccount1 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object4 = ((Result)object0).unbox-impl();
                label_58:
                    Throwable throwable2 = Result.exceptionOrNull-impl(object4);
                    if(throwable2 != null) {
                        goto label_72;
                    }
                    AccessTokenInfo accessTokenInfo0 = (AccessTokenInfo)object4;
                    String s = DaumLoginKakaoApi.getAccessToken$default(DaumLoginKakaoApi.INSTANCE, null, 1, null);
                    if(s == null) {
                        s = "";
                    }
                    if(T.isBlank(s)) {
                        throw new DaumLoginSdkException(null, null, null, 7, null);
                    }
                    DaumLoginWebApi daumLoginWebApi1 = c.getDaumLoginWebApi();
                    daumLoginRepository$backgroundLogin$10.L$0 = daumLoginAccount1;
                    daumLoginRepository$backgroundLogin$10.label = 5;
                    object5 = daumLoginWebApi1.performSsoLogin-gIAlu-s(s, daumLoginRepository$backgroundLogin$10);
                    if(object5 == object1) {
                        return object1;
                    label_72:
                        daumLoginSdkException0 = DaumLoginSdkExceptionKt.toDaumLoginSdkException(throwable2);
                        if(DaumLoginKakaoApi.INSTANCE.isInvalidTokenError(throwable2)) {
                            daumLoginRepository$backgroundLogin$10.L$0 = daumLoginAccount1;
                            daumLoginRepository$backgroundLogin$10.L$1 = daumLoginSdkException0;
                            daumLoginRepository$backgroundLogin$10.label = 4;
                            if(DaumLoginAccountRepository.INSTANCE.removeLastLoginAccount(daumLoginRepository$backgroundLogin$10) == object1) {
                                return object1;
                            }
                            daumLoginSdkException1 = daumLoginSdkException0;
                            daumLoginAccount2 = daumLoginAccount1;
                            goto label_87;
                        }
                        else {
                            daumLoginAccount2 = daumLoginAccount1;
                            throw daumLoginSdkException0;
                        }
                        throw daumLoginSdkException0;
                    }
                    goto label_93;
                }
                catch(Throwable throwable1) {
                    daumLoginAccount2 = daumLoginAccount1;
                    goto label_126;
                }
                return object1;
            }
            case 4: {
                daumLoginSdkException1 = (DaumLoginSdkException)daumLoginRepository$backgroundLogin$10.L$1;
                daumLoginAccount2 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_87:
                    net.daum.mf.login.data.login.a.INSTANCE.setLogoutCompletely(daumLoginSdkException1);
                    daumLoginSdkException0 = daumLoginSdkException1;
                    throw daumLoginSdkException0;
                }
                catch(Throwable throwable1) {
                    goto label_126;
                }
            }
            case 5: {
                daumLoginAccount1 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object5 = ((Result)object0).unbox-impl();
                label_93:
                    if(Result.isSuccess-impl(object5)) {
                        daumLoginAccount3 = DaumLoginAccountKt.toLoginAccount(((DaumLoginResult)object5));
                        daumLoginRepository$backgroundLogin$10.L$0 = daumLoginAccount1;
                        daumLoginRepository$backgroundLogin$10.L$1 = object5;
                        daumLoginRepository$backgroundLogin$10.L$2 = daumLoginAccount3;
                        daumLoginRepository$backgroundLogin$10.L$3 = daumLoginAccount3;
                        daumLoginRepository$backgroundLogin$10.label = 6;
                        if(DaumLoginAccountRepository.INSTANCE.setLastLoginAccount(daumLoginAccount3, daumLoginRepository$backgroundLogin$10) == object1) {
                            return object1;
                        }
                        daumLoginAccount2 = daumLoginAccount1;
                        daumLoginAccount4 = daumLoginAccount3;
                        object6 = object5;
                        goto label_117;
                    }
                    else {
                        daumLoginAccount2 = daumLoginAccount1;
                    }
                    goto label_120;
                }
                catch(Throwable throwable1) {
                    daumLoginAccount2 = daumLoginAccount1;
                    goto label_126;
                }
                return object1;
            }
            case 6: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        daumLoginAccount4 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$3;
        DaumLoginAccount daumLoginAccount5 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$2;
        object6 = daumLoginRepository$backgroundLogin$10.L$1;
        daumLoginAccount2 = (DaumLoginAccount)daumLoginRepository$backgroundLogin$10.L$0;
        try {
            r.throwOnFailure(object0);
        label_117:
            Login daumLoginState$Result$Login0 = new Login(daumLoginAccount4);
            net.daum.mf.login.data.login.a.INSTANCE.setLogin(daumLoginState$Result$Login0);
            object5 = object6;
        label_120:
            if(Result.exceptionOrNull-impl(object5) != null) {
                net.daum.mf.login.util.c.INSTANCE.expireLoginCookies();
            }
            r.throwOnFailure(object5);
            object7 = Result.constructor-impl(((DaumLoginResult)object5));
            goto label_127;
        }
        catch(Throwable throwable1) {
        }
    label_126:
        object7 = Result.constructor-impl(r.createFailure(throwable1));
    label_127:
        Throwable throwable3 = Result.exceptionOrNull-impl(object7);
        if(throwable3 != null) {
            net.daum.mf.login.data.login.a a0 = net.daum.mf.login.data.login.a.INSTANCE;
            if(!(((DaumLoginState)a0.getLoginStateFlow().getValue()) instanceof Logout)) {
                a0.setLogoutTemporary(daumLoginAccount2, DaumLoginSdkExceptionKt.toDaumLoginSdkException(throwable3));
            }
        }
        return object7;
    }

    public final Object login-gIAlu-s(OAuthToken oAuthToken0, d d0) {
        Object object2;
        Throwable throwable0;
        Object object4;
        Object object3;
        DaumLoginAccount daumLoginAccount0;
        OAuthToken oAuthToken1;
        OAuthToken oAuthToken2;
        DaumLoginState daumLoginState0;
        Object object5;
        net.daum.mf.login.data.login.DaumLoginRepository.login.1 daumLoginRepository$login$10;
        if(d0 instanceof net.daum.mf.login.data.login.DaumLoginRepository.login.1) {
            daumLoginRepository$login$10 = (net.daum.mf.login.data.login.DaumLoginRepository.login.1)d0;
            int v = daumLoginRepository$login$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepository$login$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        DaumLoginRepository.this = daumLoginRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginRepository.this.login-gIAlu-s(null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginRepository$login$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepository$login$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    DaumLoginRepository.this = daumLoginRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginRepository.this.login-gIAlu-s(null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginRepository$login$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepository$login$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    DaumLoginState daumLoginState1 = (DaumLoginState)net.daum.mf.login.data.login.a.INSTANCE.getLoginStateFlow().getValue();
                    net.daum.mf.login.data.login.a.setInProgress$default(net.daum.mf.login.data.login.a.INSTANCE, null, 1, null);
                    daumLoginRepository$login$10.L$0 = oAuthToken0;
                    daumLoginRepository$login$10.L$1 = daumLoginState1;
                    daumLoginRepository$login$10.label = 1;
                    if(DaumLoginAccountRepository.INSTANCE.removeLastLoginAccount(daumLoginRepository$login$10) == object1) {
                        return object1;
                    }
                    oAuthToken2 = oAuthToken0;
                    daumLoginState0 = daumLoginState1;
                label_43:
                    if(DaumLoginStateKt.isLogin(daumLoginState0)) {
                        DaumLoginWebApi daumLoginWebApi0 = c.getDaumLoginWebApi();
                        daumLoginRepository$login$10.L$0 = oAuthToken2;
                        daumLoginRepository$login$10.L$1 = null;
                        daumLoginRepository$login$10.label = 2;
                        object0 = daumLoginWebApi0.performLogout(daumLoginRepository$login$10);
                        if(object0 == object1) {
                            return object1;
                        }
                        oAuthToken1 = oAuthToken2;
                    label_52:
                        if(!((Boolean)object0).booleanValue()) {
                            net.daum.mf.login.util.c.INSTANCE.expireLoginCookies();
                        }
                        oAuthToken2 = oAuthToken1;
                    }
                    DaumLoginWebApi daumLoginWebApi1 = c.getDaumLoginWebApi();
                    daumLoginRepository$login$10.L$0 = null;
                    daumLoginRepository$login$10.L$1 = null;
                    daumLoginRepository$login$10.label = 3;
                    object4 = daumLoginWebApi1.performSsoLogin-gIAlu-s(oAuthToken2.getAccessToken(), daumLoginRepository$login$10);
                    if(object4 == object1) {
                        return object1;
                    }
                label_62:
                    object3 = object4;
                    if(Result.isSuccess-impl(object3)) {
                        daumLoginAccount0 = DaumLoginAccountKt.toLoginAccount(((DaumLoginResult)object3));
                        daumLoginRepository$login$10.L$0 = object3;
                        daumLoginRepository$login$10.L$1 = daumLoginAccount0;
                        daumLoginRepository$login$10.L$2 = daumLoginAccount0;
                        daumLoginRepository$login$10.label = 4;
                        if(DaumLoginAccountRepository.INSTANCE.setLastLoginAccount(daumLoginAccount0, daumLoginRepository$login$10) == object1) {
                            return object1;
                        }
                    label_71:
                        Login daumLoginState$Result$Login0 = new Login(daumLoginAccount0);
                        net.daum.mf.login.data.login.a.INSTANCE.setLogin(daumLoginState$Result$Login0);
                    }
                    if(Result.exceptionOrNull-impl(object3) != null) {
                        net.daum.mf.login.util.c.INSTANCE.expireLoginCookies();
                    }
                    r.throwOnFailure(object3);
                    object5 = Result.constructor-impl(((DaumLoginResult)object3));
                    goto label_80;
                }
                catch(Throwable throwable1) {
                }
                break;
            }
            case 1: {
                daumLoginState0 = (DaumLoginState)daumLoginRepository$login$10.L$1;
                oAuthToken2 = (OAuthToken)daumLoginRepository$login$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_43;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            case 2: {
                oAuthToken1 = (OAuthToken)daumLoginRepository$login$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_52;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            case 3: {
                goto label_23;
            }
            case 4: {
                daumLoginAccount0 = (DaumLoginAccount)daumLoginRepository$login$10.L$2;
                DaumLoginAccount daumLoginAccount1 = (DaumLoginAccount)daumLoginRepository$login$10.L$1;
                object3 = daumLoginRepository$login$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_71;
                label_23:
                    r.throwOnFailure(object0);
                    object4 = ((Result)object0).unbox-impl();
                    goto label_62;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            case 5: {
                throwable0 = (Throwable)daumLoginRepository$login$10.L$1;
                object2 = daumLoginRepository$login$10.L$0;
                r.throwOnFailure(object0);
                ((Result)object0).unbox-impl();
                goto label_90;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object5 = Result.constructor-impl(r.createFailure(throwable1));
    label_80:
        Throwable throwable2 = Result.exceptionOrNull-impl(object5);
        if(throwable2 != null) {
            daumLoginRepository$login$10.L$0 = object5;
            daumLoginRepository$login$10.L$1 = throwable2;
            daumLoginRepository$login$10.L$2 = null;
            daumLoginRepository$login$10.label = 5;
            if(DaumLoginKakaoApi.INSTANCE.logout-IoAF18A(daumLoginRepository$login$10) == object1) {
                return object1;
            }
            object2 = object5;
            throwable0 = throwable2;
        label_90:
            DaumLoginSdkException daumLoginSdkException0 = DaumLoginSdkExceptionKt.toDaumLoginSdkException(throwable0);
            net.daum.mf.login.data.login.a.INSTANCE.setLogoutCompletely(daumLoginSdkException0);
            return object2;
        }
        return object5;
    }

    public final Object logout-IoAF18A(d d0) {
        Object object1;
        Object object0;
        net.daum.mf.login.data.login.DaumLoginRepository.logout.1 daumLoginRepository$logout$10;
        if(d0 instanceof net.daum.mf.login.data.login.DaumLoginRepository.logout.1) {
            daumLoginRepository$logout$10 = (net.daum.mf.login.data.login.DaumLoginRepository.logout.1)d0;
            int v = daumLoginRepository$logout$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepository$logout$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginRepository.this = daumLoginRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginRepository.this.logout-IoAF18A(this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginRepository$logout$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepository$logout$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginRepository.this = daumLoginRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginRepository.this.logout-IoAF18A(this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        try {
            object0 = daumLoginRepository$logout$10.result;
            object1 = a.getCOROUTINE_SUSPENDED();
            switch(daumLoginRepository$logout$10.label) {
                case 0: {
                    goto label_13;
                }
                case 1: {
                    goto label_18;
                }
                case 2: {
                    goto label_25;
                }
                case 3: {
                    goto label_31;
                }
            }
        }
        catch(Throwable throwable0) {
            return Result.constructor-impl(r.createFailure(throwable0));
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    label_13:
        r.throwOnFailure(object0);
        try {
            net.daum.mf.login.data.login.a.setInProgress$default(net.daum.mf.login.data.login.a.INSTANCE, null, 1, null);
            daumLoginRepository$logout$10.label = 1;
            if(DaumLoginKakaoApi.INSTANCE.logout-IoAF18A(daumLoginRepository$logout$10) == object1) {
                return object1;
            label_18:
                r.throwOnFailure(object0);
                ((Result)object0).unbox-impl();
            }
            DaumLoginWebApi daumLoginWebApi0 = c.getDaumLoginWebApi();
            daumLoginRepository$logout$10.label = 2;
            object0 = daumLoginWebApi0.performLogout(daumLoginRepository$logout$10);
            if(object0 == object1) {
                return object1;
            label_25:
                r.throwOnFailure(object0);
            }
            if(!((Boolean)object0).booleanValue()) {
                net.daum.mf.login.util.c.INSTANCE.expireLoginCookies();
            }
            daumLoginRepository$logout$10.label = 3;
            if(DaumLoginAccountRepository.INSTANCE.removeLastLoginAccount(daumLoginRepository$logout$10) == object1) {
                return object1;
            label_31:
                r.throwOnFailure(object0);
            }
            net.daum.mf.login.data.login.a.setLogoutCompletely$default(net.daum.mf.login.data.login.a.INSTANCE, null, 1, null);
            return L.INSTANCE;
        }
        catch(Throwable throwable0) {
            return Result.constructor-impl(r.createFailure(throwable0));
        }
    }

    public final boolean refreshLogin() {
        net.daum.mf.login.data.login.a a0 = net.daum.mf.login.data.login.a.INSTANCE;
        DaumLoginState daumLoginState0 = (DaumLoginState)a0.getLoginStateFlow().getValue();
        if(!(daumLoginState0 instanceof Init) && !(daumLoginState0 instanceof Temporary) && (!(daumLoginState0 instanceof Login) || !daumLoginState0.isRefreshNeeded$daum_login_sdk_release())) {
            return false;
        }
        a0.setInProgress(DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0));
        l.launch$default(net.daum.mf.login.a.INSTANCE.getMain(), null, null, new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.data.login.DaumLoginRepository.refreshLogin.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.data.login.DaumLoginRepository.refreshLogin.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DaumLoginRepository.INSTANCE.backgroundLogin-IoAF18A(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        ((Result)object0).unbox-impl();
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
        return true;
    }

    public final void syncWithCookie() {
        net.daum.mf.login.data.login.a a0 = net.daum.mf.login.data.login.a.INSTANCE;
        DaumLoginState daumLoginState0 = (DaumLoginState)a0.getLoginStateFlow().getValue();
        if(daumLoginState0 instanceof Login) {
            DaumLoginAccount daumLoginAccount0 = ((Login)daumLoginState0).getAccount();
            net.daum.mf.login.util.c c0 = net.daum.mf.login.util.c.INSTANCE;
            if(!c0.hasDaumLoginCookie() || !c0.hasKakaoLoginCookie()) {
                c0.expireLoginCookies();
                a0.setLogoutTemporary(daumLoginAccount0, new DaumLoginSdkException(DaumLoginErrorCode.INVALID_COOKIE, null, null, 6, null));
            }
            else {
                String s = daumLoginAccount0.getKakaoAccountId();
                if(s == null) {
                    s = "";
                }
                if(!c0.isKakaoAccountIdMatch(s)) {
                    c0.expireLoginCookies();
                    a0.setLogoutTemporary(daumLoginAccount0, new DaumLoginSdkException(DaumLoginErrorCode.INVALID_COOKIE, null, null, 6, null));
                }
            }
        }
    }

    public final Object updateDaumId-gIAlu-s(String s, d d0) {
        Login daumLoginState$Result$Login0;
        String s1;
        net.daum.mf.login.data.login.DaumLoginRepository.updateDaumId.1 daumLoginRepository$updateDaumId$10;
        if(d0 instanceof net.daum.mf.login.data.login.DaumLoginRepository.updateDaumId.1) {
            daumLoginRepository$updateDaumId$10 = (net.daum.mf.login.data.login.DaumLoginRepository.updateDaumId.1)d0;
            int v = daumLoginRepository$updateDaumId$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepository$updateDaumId$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        DaumLoginRepository.this = daumLoginRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginRepository.this.updateDaumId-gIAlu-s(null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginRepository$updateDaumId$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepository$updateDaumId$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    DaumLoginRepository.this = daumLoginRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginRepository.this.updateDaumId-gIAlu-s(null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginRepository$updateDaumId$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepository$updateDaumId$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    DaumLoginAccount daumLoginAccount0 = DaumLoginStateKt.getLoginAccountOrNull(((DaumLoginState)net.daum.mf.login.data.login.a.INSTANCE.getLoginStateFlow().getValue()));
                    if(daumLoginAccount0 == null) {
                        s1 = s;
                    }
                    else {
                        DaumLoginAccount daumLoginAccount1 = DaumLoginAccount.copy$default(daumLoginAccount0, null, null, s, null, null, 0L, 59, null);
                        daumLoginRepository$updateDaumId$10.L$0 = s;
                        daumLoginRepository$updateDaumId$10.L$1 = daumLoginAccount1;
                        daumLoginRepository$updateDaumId$10.L$2 = daumLoginAccount1;
                        daumLoginRepository$updateDaumId$10.label = 1;
                        if(DaumLoginAccountRepository.INSTANCE.setLastLoginAccount(daumLoginAccount1, daumLoginRepository$updateDaumId$10) == object1) {
                            return object1;
                        }
                        s1 = s;
                        daumLoginState$Result$Login0 = new Login(daumLoginAccount1);
                        net.daum.mf.login.data.login.a.INSTANCE.setLogin(daumLoginState$Result$Login0);
                    }
                    return Result.constructor-impl(new DaumLoginMailCreationResult(s1));
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                DaumLoginAccount daumLoginAccount2 = (DaumLoginAccount)daumLoginRepository$updateDaumId$10.L$2;
                DaumLoginAccount daumLoginAccount3 = (DaumLoginAccount)daumLoginRepository$updateDaumId$10.L$1;
                s1 = (String)daumLoginRepository$updateDaumId$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    daumLoginState$Result$Login0 = new Login(daumLoginAccount2);
                    net.daum.mf.login.data.login.a.INSTANCE.setLogin(daumLoginState$Result$Login0);
                    return Result.constructor-impl(new DaumLoginMailCreationResult(s1));
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return Result.constructor-impl(r.createFailure(throwable0));
    }

    public final Object withDraw-IoAF18A(d d0) {
        net.daum.mf.login.data.login.DaumLoginRepository.withDraw.1 daumLoginRepository$withDraw$10;
        if(d0 instanceof net.daum.mf.login.data.login.DaumLoginRepository.withDraw.1) {
            daumLoginRepository$withDraw$10 = (net.daum.mf.login.data.login.DaumLoginRepository.withDraw.1)d0;
            int v = daumLoginRepository$withDraw$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepository$withDraw$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginRepository.this = daumLoginRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginRepository.this.withDraw-IoAF18A(this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginRepository$withDraw$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepository$withDraw$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginRepository.this = daumLoginRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginRepository.this.withDraw-IoAF18A(this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginRepository$withDraw$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepository$withDraw$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    daumLoginRepository$withDraw$10.label = 1;
                    if(DaumLoginAccountRepository.INSTANCE.removeLastLoginAccount(daumLoginRepository$withDraw$10) == object1) {
                        return object1;
                    label_17:
                        r.throwOnFailure(object0);
                    }
                    net.daum.mf.login.util.c.INSTANCE.expireLoginCookies();
                    net.daum.mf.login.data.login.a.setLogoutCompletely$default(net.daum.mf.login.data.login.a.INSTANCE, null, 1, null);
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                goto label_17;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return Result.constructor-impl(r.createFailure(throwable0));
    }
}


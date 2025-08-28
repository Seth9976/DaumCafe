package net.daum.android.cafe.feature.login.daum.repository;

import U7.p;
import Yb.e;
import Yb.f;
import Yb.g;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.mf.login.DaumLoginSdk;
import net.daum.mf.login.model.DaumLoginAccount;
import net.daum.mf.login.model.DaumLoginSdkException;
import net.daum.mf.login.model.DaumLoginState.InProgress;
import net.daum.mf.login.model.DaumLoginState.Result.Login;
import net.daum.mf.login.model.DaumLoginState.Result.Logout;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;

public final class DaumLoginRepositoryImpl implements a {
    public final DaumLoginSdk a;
    public final e0 b;
    public final h c;
    public final e0 d;
    public DaumLoginAccount e;

    public DaumLoginRepositoryImpl() {
        super();
        DaumLoginSdk daumLoginSdk0 = DaumLoginSdk.INSTANCE;
        this.a = daumLoginSdk0;
        Yb.h h0 = null;
        V v0 = W.CoroutineScope(j0.getMain().getImmediate().plus(o1.SupervisorJob$default(null, 1, null)));
        b b0 = new b(j.onEach(daumLoginSdk0.getLoginStateFlow(), new p(null) {
            Object L$0;
            int label;

            {
                DaumLoginRepositoryImpl.this = daumLoginRepositoryImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.loginStateFlow.1(DaumLoginRepositoryImpl.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((DaumLoginState)object0), ((d)object1));
            }

            public final Object invoke(DaumLoginState daumLoginState0, d d0) {
                return ((net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.loginStateFlow.1)this.create(daumLoginState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                DaumLoginState daumLoginState0 = (DaumLoginState)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                DaumLoginRepositoryImpl daumLoginRepositoryImpl0 = DaumLoginRepositoryImpl.this;
                if(daumLoginState0 instanceof Login) {
                    DaumLoginAccount daumLoginAccount0 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
                    if(daumLoginAccount0 != null) {
                        DaumLoginRepositoryImpl.access$setLastLoginAccountInMemory$p(daumLoginRepositoryImpl0, daumLoginAccount0);
                    }
                }
                return L.INSTANCE;
            }
        }), this);
        f f0 = DaumLoginRepositoryImpl.b(((DaumLoginState)daumLoginSdk0.getLoginStateFlow().getValue()));
        this.b = j.stateIn(b0, v0, c0.Companion.getEagerly(), f0);
        this.c = j.distinctUntilChanged(new net.daum.android.cafe.feature.login.daum.repository.a(this.getLoginStateFlow()));
        c c0 = new c(daumLoginSdk0.getExceptionStateFlow(), this);
        c0 c00 = c0.Companion.getEagerly();
        DaumLoginSdkException daumLoginSdkException0 = (DaumLoginSdkException)daumLoginSdk0.getExceptionStateFlow().getValue();
        if(daumLoginSdkException0 != null) {
            h0 = new Yb.h(daumLoginSdkException0.getErrorCode().name(), daumLoginSdkException0.getMessage(), daumLoginSdkException0.getCause());
        }
        this.d = j.stateIn(c0, v0, c00, h0);
        daumLoginSdk0.startRefreshLogin();
    }

    public final Object a(d d0) {
        DaumLoginRepositoryImpl.getLastLoginAccount.1 daumLoginRepositoryImpl$getLastLoginAccount$10;
        if(d0 instanceof DaumLoginRepositoryImpl.getLastLoginAccount.1) {
            daumLoginRepositoryImpl$getLastLoginAccount$10 = (DaumLoginRepositoryImpl.getLastLoginAccount.1)d0;
            int v = daumLoginRepositoryImpl$getLastLoginAccount$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepositoryImpl$getLastLoginAccount$10 = new DaumLoginRepositoryImpl.getLastLoginAccount.1(this, d0);
            }
            else {
                daumLoginRepositoryImpl$getLastLoginAccount$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepositoryImpl$getLastLoginAccount$10 = new DaumLoginRepositoryImpl.getLastLoginAccount.1(this, d0);
        }
        Object object0 = daumLoginRepositoryImpl$getLastLoginAccount$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepositoryImpl$getLastLoginAccount$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginRepositoryImpl$getLastLoginAccount$10.label = 1;
                object0 = this.a.getLastLoginAccount(daumLoginRepositoryImpl$getLastLoginAccount$10);
                if(object0 == object1) {
                    return object1;
                }
                return ((DaumLoginAccount)object0) == null ? this.e : ((DaumLoginAccount)object0);
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((DaumLoginAccount)object0) == null ? this.e : ((DaumLoginAccount)object0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object access$getLastLoginAccount(DaumLoginRepositoryImpl daumLoginRepositoryImpl0, d d0) {
        return daumLoginRepositoryImpl0.a(d0);
    }

    public static final void access$setLastLoginAccountInMemory$p(DaumLoginRepositoryImpl daumLoginRepositoryImpl0, DaumLoginAccount daumLoginAccount0) {
        daumLoginRepositoryImpl0.e = daumLoginAccount0;
    }

    public static final f access$toCafeLoginState(DaumLoginRepositoryImpl daumLoginRepositoryImpl0, DaumLoginState daumLoginState0) {
        daumLoginRepositoryImpl0.getClass();
        return DaumLoginRepositoryImpl.b(daumLoginState0);
    }

    public static final Yb.h access$toModel(DaumLoginRepositoryImpl daumLoginRepositoryImpl0, DaumLoginSdkException daumLoginSdkException0) {
        daumLoginRepositoryImpl0.getClass();
        return new Yb.h(daumLoginSdkException0.getErrorCode().name(), daumLoginSdkException0.getMessage(), daumLoginSdkException0.getCause());
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public Object awaitLoginState(d d0) {
        DaumLoginRepositoryImpl daumLoginRepositoryImpl0;
        net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.awaitLoginState.1 daumLoginRepositoryImpl$awaitLoginState$10;
        if(d0 instanceof net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.awaitLoginState.1) {
            daumLoginRepositoryImpl$awaitLoginState$10 = (net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.awaitLoginState.1)d0;
            int v = daumLoginRepositoryImpl$awaitLoginState$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepositoryImpl$awaitLoginState$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginRepositoryImpl.this = daumLoginRepositoryImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginRepositoryImpl.this.awaitLoginState(this);
                    }
                };
            }
            else {
                daumLoginRepositoryImpl$awaitLoginState$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepositoryImpl$awaitLoginState$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginRepositoryImpl.this = daumLoginRepositoryImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginRepositoryImpl.this.awaitLoginState(this);
                }
            };
        }
        Object object0 = daumLoginRepositoryImpl$awaitLoginState$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepositoryImpl$awaitLoginState$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginRepositoryImpl$awaitLoginState$10.L$0 = this;
                daumLoginRepositoryImpl$awaitLoginState$10.label = 1;
                object0 = this.a.awaitLoginResult(daumLoginRepositoryImpl$awaitLoginState$10);
                if(object0 == object1) {
                    return object1;
                }
                daumLoginRepositoryImpl0 = this;
                break;
            }
            case 1: {
                daumLoginRepositoryImpl0 = (DaumLoginRepositoryImpl)daumLoginRepositoryImpl$awaitLoginState$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        daumLoginRepositoryImpl0.getClass();
        return DaumLoginRepositoryImpl.b(((DaumLoginState)object0));
    }

    public static f b(DaumLoginState daumLoginState0) {
        f f0 = Yb.d.INSTANCE;
        Throwable throwable0 = null;
        if(daumLoginState0 instanceof InProgress) {
            DaumLoginAccount daumLoginAccount0 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
            f0 = new e((daumLoginAccount0 == null ? null : DaumLoginRepositoryImpl.c(daumLoginAccount0)));
        }
        if(daumLoginState0 instanceof Login) {
            DaumLoginAccount daumLoginAccount1 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
            if(daumLoginAccount1 != null) {
                f0 = new Yb.a(DaumLoginRepositoryImpl.c(daumLoginAccount1));
            }
        }
        if(daumLoginState0 instanceof Logout) {
            DaumLoginAccount daumLoginAccount2 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
            g g0 = daumLoginAccount2 == null ? null : DaumLoginRepositoryImpl.c(daumLoginAccount2);
            DaumLoginSdkException daumLoginSdkException0 = DaumLoginStateKt.getExceptionOrNull(daumLoginState0);
            if(daumLoginSdkException0 != null) {
                throwable0 = daumLoginSdkException0.getCause();
            }
            return new Yb.b(g0, throwable0);
        }
        return f0;
    }

    public static g c(DaumLoginAccount daumLoginAccount0) {
        return new g(daumLoginAccount0.getLoginId(), daumLoginAccount0.getUserId(), daumLoginAccount0.getDaumId(), daumLoginAccount0.getKakaoAccountId(), daumLoginAccount0.getKakaoEmailId());
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public e0 getExceptionStateFlow() {
        return this.d;
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public Object getLastLoginUserId(d d0) {
        net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.getLastLoginUserId.1 daumLoginRepositoryImpl$getLastLoginUserId$10;
        if(d0 instanceof net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.getLastLoginUserId.1) {
            daumLoginRepositoryImpl$getLastLoginUserId$10 = (net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.getLastLoginUserId.1)d0;
            int v = daumLoginRepositoryImpl$getLastLoginUserId$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepositoryImpl$getLastLoginUserId$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginRepositoryImpl.this = daumLoginRepositoryImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginRepositoryImpl.this.getLastLoginUserId(this);
                    }
                };
            }
            else {
                daumLoginRepositoryImpl$getLastLoginUserId$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepositoryImpl$getLastLoginUserId$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginRepositoryImpl.this = daumLoginRepositoryImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginRepositoryImpl.this.getLastLoginUserId(this);
                }
            };
        }
        Object object0 = daumLoginRepositoryImpl$getLastLoginUserId$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepositoryImpl$getLastLoginUserId$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginRepositoryImpl$getLastLoginUserId$10.label = 1;
                object0 = this.a(daumLoginRepositoryImpl$getLastLoginUserId$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ((DaumLoginAccount)object0) == null ? null : ((DaumLoginAccount)object0).getUserId();
        return object2 == null ? "" : object2;
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public h getLoginStateChangedFlow() {
        return this.c;
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public e0 getLoginStateFlow() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public Object refreshLoginState(d d0) {
        return !this.a.startRefreshLogin() && !((f)this.getLoginStateFlow().getValue()).isLoading() ? ((f)this.getLoginStateFlow().getValue()) : this.awaitLoginState(d0);
    }

    @Override  // net.daum.android.cafe.feature.login.domain.repository.a
    public Object startLogout(d d0) {
        Object object0 = this.a.startLogout(d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


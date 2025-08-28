package net.daum.android.cafe.feature.login.di;

import U7.p;
import Yb.f;
import Yb.g;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.w;
import r7.b;

public final class LoginComponentManager implements b {
    public final a b;
    public final I7.a c;
    public net.daum.android.cafe.feature.login.di.b d;
    public g e;

    public LoginComponentManager(V v0, a a0, I7.a a1) {
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(a0, "loginRepository");
        A.checkNotNullParameter(a1, "loginComponentProvider");
        super();
        this.b = a0;
        this.c = a1;
        this.d = ((w)(((net.daum.android.cafe.feature.login.di.a)a1.get()))).build();
        this.e = ((f)((DaumLoginRepositoryImpl)a0).getLoginStateFlow().getValue()).getData();
        l.launch$default(v0, null, null, new p(null) {
            int label;

            {
                LoginComponentManager.this = loginComponentManager0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.feature.login.di.LoginComponentManager.1(LoginComponentManager.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.feature.login.di.LoginComponentManager.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = ((DaumLoginRepositoryImpl)LoginComponentManager.access$getLoginRepository$p(LoginComponentManager.this)).getLoginStateChangedFlow();
                        c c0 = new c(LoginComponentManager.this);
                        this.label = 1;
                        return h0.collect(c0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public static final a access$getLoginRepository$p(LoginComponentManager loginComponentManager0) {
        return loginComponentManager0.b;
    }

    public static final void access$rebuildComponent(LoginComponentManager loginComponentManager0) {
        loginComponentManager0.d = ((w)(((net.daum.android.cafe.feature.login.di.a)loginComponentManager0.c.get()))).build();
    }

    @Override  // r7.b
    public Object generatedComponent() {
        return this.generatedComponent();
    }

    public net.daum.android.cafe.feature.login.di.b generatedComponent() {
        return this.d;
    }

    public final g getLastLoginState() {
        return this.e;
    }

    public final void setLastLoginState(g g0) {
        this.e = g0;
    }
}


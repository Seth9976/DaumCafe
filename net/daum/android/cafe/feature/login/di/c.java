package net.daum.android.cafe.feature.login.di;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.i;

public final class c implements i {
    public final LoginComponentManager b;

    public c(LoginComponentManager loginComponentManager0) {
        this.b = loginComponentManager0;
        super();
    }

    public final Object emit(Yb.c c0, d d0) {
        LoginComponentManager loginComponentManager0 = this.b;
        if(A.areEqual(loginComponentManager0.getLastLoginState(), c0.getData())) {
            return L.INSTANCE;
        }
        loginComponentManager0.setLastLoginState(c0.getData());
        LoginComponentManager.access$rebuildComponent(loginComponentManager0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Yb.c)object0), d0);
    }
}


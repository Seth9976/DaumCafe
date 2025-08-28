package Yb;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class f {
    public final g a;

    public f(g g0, s s0) {
        super();
        this.a = g0;
    }

    public g getData() {
        return this.a;
    }

    public g invoke() {
        return this.getData();
    }

    public final boolean isLoading() {
        return this instanceof e;
    }

    public final boolean isLogin() {
        return this instanceof a;
    }

    public final boolean isLogout() {
        return this instanceof b;
    }

    public final f onLogin(l l0) {
        A.checkNotNullParameter(l0, "block");
        if(this instanceof a) {
            l0.invoke(((a)this).getData());
        }
        return this;
    }

    public final f onLogout(l l0) {
        A.checkNotNullParameter(l0, "block");
        if(this instanceof b) {
            l0.invoke(this);
        }
        return this;
    }
}


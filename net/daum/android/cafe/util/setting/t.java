package net.daum.android.cafe.util.setting;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.P;

public final class t {
    public static final int $stable;
    public static final UserDataStoreManager.FlowConnector.Companion Companion;
    public final P a;
    public final Object b;
    public final N0 c;

    static {
        t.Companion = new UserDataStoreManager.FlowConnector.Companion(null);
        t.$stable = 8;
    }

    public t(P p0, Object object0, N0 n00) {
        A.checkNotNullParameter(p0, "destValueFlow");
        super();
        this.a = p0;
        this.b = object0;
        this.c = n00;
    }

    public final P component1() {
        return this.a;
    }

    public final Object component2() {
        return this.b;
    }

    public final N0 component3() {
        return this.c;
    }

    public final t copy(P p0, Object object0, N0 n00) {
        A.checkNotNullParameter(p0, "destValueFlow");
        return new t(p0, object0, n00);
    }

    public static t copy$default(t t0, P p0, Object object0, N0 n00, int v, Object object1) {
        if((v & 1) != 0) {
            p0 = t0.a;
        }
        if((v & 2) != 0) {
            object0 = t0.b;
        }
        if((v & 4) != 0) {
            n00 = t0.c;
        }
        return t0.copy(p0, object0, n00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof t)) {
            return false;
        }
        if(!A.areEqual(this.a, ((t)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((t)object0).b) ? A.areEqual(this.c, ((t)object0).c) : false;
    }

    public final N0 getConnectJob() {
        return this.c;
    }

    public final Object getDefValue() {
        return this.b;
    }

    public final P getDestValueFlow() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        N0 n00 = this.c;
        if(n00 != null) {
            v1 = n00.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "FlowConnector(destValueFlow=" + this.a + ", defValue=" + this.b + ", connectJob=" + this.c + ")";
    }
}


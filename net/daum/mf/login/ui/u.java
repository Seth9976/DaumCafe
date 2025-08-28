package net.daum.mf.login.ui;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class u {
    public final DaumLoginBridgeUiMode a;
    public final boolean b;
    public final t c;

    public u() {
        this(null, false, null, 7, null);
    }

    public u(DaumLoginBridgeUiMode daumLoginBridgeUiMode0, boolean z, t t0) {
        super();
        this.a = daumLoginBridgeUiMode0;
        this.b = z;
        this.c = t0;
    }

    public u(DaumLoginBridgeUiMode daumLoginBridgeUiMode0, boolean z, t t0, int v, s s0) {
        if((v & 1) != 0) {
            daumLoginBridgeUiMode0 = null;
        }
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            t0 = null;
        }
        this(daumLoginBridgeUiMode0, z, t0);
    }

    public final DaumLoginBridgeUiMode component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final t component3() {
        return this.c;
    }

    public final u copy(DaumLoginBridgeUiMode daumLoginBridgeUiMode0, boolean z, t t0) {
        return new u(daumLoginBridgeUiMode0, z, t0);
    }

    public static u copy$default(u u0, DaumLoginBridgeUiMode daumLoginBridgeUiMode0, boolean z, t t0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginBridgeUiMode0 = u0.a;
        }
        if((v & 2) != 0) {
            z = u0.b;
        }
        if((v & 4) != 0) {
            t0 = u0.c;
        }
        return u0.copy(daumLoginBridgeUiMode0, z, t0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        if(!A.areEqual(this.a, ((u)object0).a)) {
            return false;
        }
        return this.b == ((u)object0).b ? A.areEqual(this.c, ((u)object0).c) : false;
    }

    public final DaumLoginBridgeUiMode getMode() {
        return this.a;
    }

    public final t getResult() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f((this.a == null ? 0 : this.a.hashCode()) * 0x1F, 0x1F, this.b);
        t t0 = this.c;
        if(t0 != null) {
            v = t0.hashCode();
        }
        return v1 + v;
    }

    public final boolean isLoading() {
        return this.b;
    }

    @Override
    public String toString() {
        return "DaumLoginBridgeUiState(mode=" + this.a + ", isLoading=" + this.b + ", result=" + this.c + ")";
    }
}


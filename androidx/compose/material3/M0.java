package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class m0 implements t1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public m0(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = v6;
        this.h = v7;
    }

    @Override  // androidx.compose.material3.t1
    public a2 badgeColor(boolean z, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(-561675044);
        a2 a20 = N1.rememberUpdatedState(b0.box-impl((z ? this.g : this.h)), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    @Override  // androidx.compose.material3.t1
    public a2 containerColor(boolean z, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(-433512770);
        a2 a20 = N1.rememberUpdatedState(b0.box-impl((z ? this.e : this.f)), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m0)) {
            return false;
        }
        if(!b0.equals-impl0(this.a, ((m0)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((m0)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((m0)object0).c)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((m0)object0).d)) {
            return false;
        }
        if(!b0.equals-impl0(this.e, ((m0)object0).e)) {
            return false;
        }
        if(!b0.equals-impl0(this.f, ((m0)object0).f)) {
            return false;
        }
        return b0.equals-impl0(this.g, ((m0)object0).g) ? b0.equals-impl0(this.h, ((m0)object0).h) : false;
    }

    public final long getSelectedBadgeColor-0d7_KjU() {
        return this.g;
    }

    public final long getSelectedContainerColor-0d7_KjU() {
        return this.e;
    }

    public final long getSelectedIconColor-0d7_KjU() {
        return this.a;
    }

    public final long getSelectedTextColor-0d7_KjU() {
        return this.c;
    }

    public final long getUnselectedBadgeColor-0d7_KjU() {
        return this.h;
    }

    public final long getUnselectedContainerColor-0d7_KjU() {
        return this.f;
    }

    public final long getUnselectedIconColor-0d7_KjU() {
        return this.b;
    }

    public final long getUnselectedTextColor-0d7_KjU() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.h) + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g);
    }

    @Override  // androidx.compose.material3.t1
    public a2 iconColor(boolean z, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x4407AEEA);
        a2 a20 = N1.rememberUpdatedState(b0.box-impl((z ? this.a : this.b)), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    @Override  // androidx.compose.material3.t1
    public a2 textColor(boolean z, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x4C00A0B6);
        a2 a20 = N1.rememberUpdatedState(b0.box-impl((z ? this.c : this.d)), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }
}


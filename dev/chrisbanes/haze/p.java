package dev.chrisbanes.haze;

import O.l;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p {
    public final long a;
    public final l b;
    public final U0 c;

    public p(long v, l l0, U0 u00, s s0) {
        A.checkNotNullParameter(l0, "bounds");
        A.checkNotNullParameter(u00, "path");
        super();
        this.a = v;
        this.b = l0;
        this.c = u00;
    }

    public final long component1-0d7_KjU() {
        return this.a;
    }

    public final l component2() {
        return this.b;
    }

    public final U0 component3() {
        return this.c;
    }

    public final p copy-ek8zF_U(long v, l l0, U0 u00) {
        A.checkNotNullParameter(l0, "bounds");
        A.checkNotNullParameter(u00, "path");
        return new p(v, l0, u00, null);
    }

    public static p copy-ek8zF_U$default(p p0, long v, l l0, U0 u00, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = p0.a;
        }
        if((v1 & 2) != 0) {
            l0 = p0.b;
        }
        if((v1 & 4) != 0) {
            u00 = p0.c;
        }
        return p0.copy-ek8zF_U(v, l0, u00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof p)) {
            return false;
        }
        if(!b0.equals-impl0(this.a, ((p)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((p)object0).b) ? A.areEqual(this.c, ((p)object0).c) : false;
    }

    public final l getBounds() {
        return this.b;
    }

    public final U0 getPath() {
        return this.c;
    }

    public final long getTint-0d7_KjU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + b0.hashCode-impl(this.a) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "Effect(tint=" + b0.toString-impl(this.a) + ", bounds=" + this.b + ", path=" + this.c + ")";
    }
}


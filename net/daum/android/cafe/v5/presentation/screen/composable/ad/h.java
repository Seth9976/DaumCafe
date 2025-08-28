package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import com.google.common.base.z;

public final class h extends i {
    public static final int $stable;
    public final boolean a;

    public h(boolean z) {
        super(null);
        this.a = z;
    }

    public final boolean component1() {
        return this.a;
    }

    public final h copy(boolean z) {
        return new h(z);
    }

    public static h copy$default(h h0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = h0.a;
        }
        return h0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? this.a == ((h)object0).a : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final boolean isError() {
        return this.a;
    }

    @Override
    public String toString() {
        return z.l(new StringBuilder("Placeholder(isError="), this.a, ")");
    }
}


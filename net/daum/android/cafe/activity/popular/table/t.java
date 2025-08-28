package net.daum.android.cafe.activity.popular.table;

import Tc.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class t implements s {
    public static final int $stable = 8;
    public l a;

    public t() {
        this(null, 1, null);
    }

    public t(l l0) {
        A.checkNotNullParameter(l0, "dataState");
        super();
        this.a = l0;
    }

    public t(l l0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            l0 = new l(null, null, 3, null);
        }
        this(l0);
    }

    public final l component1() {
        return this.a;
    }

    public final t copy(l l0) {
        A.checkNotNullParameter(l0, "dataState");
        return new t(l0);
    }

    public static t copy$default(t t0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = t0.a;
        }
        return t0.copy(l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? A.areEqual(this.a, ((t)object0).a) : false;
    }

    public final l getDataState() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final void setDataState(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.a = l0;
    }

    @Override
    public String toString() {
        return "PopularTableListUiState(dataState=" + this.a + ")";
    }
}


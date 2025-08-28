package net.daum.android.cafe.v5.presentation.screen.otable.details;

import Tc.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class v implements s {
    public static final int $stable;
    public final l a;

    public v() {
        this(null, 1, null);
    }

    public v(l l0) {
        A.checkNotNullParameter(l0, "suspendProfileList");
        super();
        this.a = l0;
    }

    public v(l l0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            l0 = new l(null, null, 3, null);
        }
        this(l0);
    }

    public final l component1() {
        return this.a;
    }

    public final v copy(l l0) {
        A.checkNotNullParameter(l0, "suspendProfileList");
        return new v(l0);
    }

    public static v copy$default(v v0, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            l0 = v0.a;
        }
        return v0.copy(l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof v ? A.areEqual(this.a, ((v)object0).a) : false;
    }

    public final l getSuspendProfileList() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OtableSuspendProfileListUiState(suspendProfileList=" + this.a + ")";
    }
}


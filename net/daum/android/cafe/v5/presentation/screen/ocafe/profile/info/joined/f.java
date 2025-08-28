package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import Tc.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class f implements s {
    public static final int $stable;
    public final l a;

    public f() {
        this(null, 1, null);
    }

    public f(l l0) {
        A.checkNotNullParameter(l0, "tableItems");
        super();
        this.a = l0;
    }

    public f(l l0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            l0 = new l(null, null, 3, null);
        }
        this(l0);
    }

    public final l component1() {
        return this.a;
    }

    public final f copy(l l0) {
        A.checkNotNullParameter(l0, "tableItems");
        return new f(l0);
    }

    public static f copy$default(f f0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = f0.a;
        }
        return f0.copy(l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final l getTableItems() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeProfileJoinedTablesUiState(tableItems=" + this.a + ")";
    }
}


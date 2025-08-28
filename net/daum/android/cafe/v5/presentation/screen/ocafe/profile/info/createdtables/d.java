package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables;

import Tc.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class d implements s {
    public static final int $stable;
    public final l a;
    public final int b;

    public d() {
        this(null, 0, 3, null);
    }

    public d(l l0, int v) {
        A.checkNotNullParameter(l0, "tableItems");
        super();
        this.a = l0;
        this.b = v;
    }

    public d(l l0, int v, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 1) != 0) {
            l0 = new l(null, null, 3, null);
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        this(l0, v);
    }

    public final l component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final d copy(l l0, int v) {
        A.checkNotNullParameter(l0, "tableItems");
        return new d(l0, v);
    }

    public static d copy$default(d d0, l l0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            l0 = d0.a;
        }
        if((v1 & 2) != 0) {
            v = d0.b;
        }
        return d0.copy(l0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        return A.areEqual(this.a, ((d)object0).a) ? this.b == ((d)object0).b : false;
    }

    public final int getTableCreateMaxCount() {
        return this.b;
    }

    public final l getTableItems() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeProfileCreatedTablesUiState(tableItems=" + this.a + ", tableCreateMaxCount=" + this.b + ")";
    }
}


package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OcafePostSearchFilter.SearchRange;

public final class t implements v {
    public static final int $stable;
    public final OcafePostSearchFilter.SearchRange a;

    public t(OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0) {
        A.checkNotNullParameter(ocafePostSearchFilter$SearchRange0, "searchRange");
        super();
        this.a = ocafePostSearchFilter$SearchRange0;
    }

    public final OcafePostSearchFilter.SearchRange component1() {
        return this.a;
    }

    public final t copy(OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0) {
        A.checkNotNullParameter(ocafePostSearchFilter$SearchRange0, "searchRange");
        return new t(ocafePostSearchFilter$SearchRange0);
    }

    public static t copy$default(t t0, OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafePostSearchFilter$SearchRange0 = t0.a;
        }
        return t0.copy(ocafePostSearchFilter$SearchRange0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? this.a == ((t)object0).a : false;
    }

    public final OcafePostSearchFilter.SearchRange getSearchRange() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "SearchRange(searchRange=" + this.a + ")";
    }
}


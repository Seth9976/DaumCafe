package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OcafePostSearchFilter.SortOrder;

public final class u implements v {
    public static final int $stable;
    public final OcafePostSearchFilter.SortOrder a;

    public u(OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafePostSearchFilter$SortOrder0, "sortOrder");
        super();
        this.a = ocafePostSearchFilter$SortOrder0;
    }

    public final OcafePostSearchFilter.SortOrder component1() {
        return this.a;
    }

    public final u copy(OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafePostSearchFilter$SortOrder0, "sortOrder");
        return new u(ocafePostSearchFilter$SortOrder0);
    }

    public static u copy$default(u u0, OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafePostSearchFilter$SortOrder0 = u0.a;
        }
        return u0.copy(ocafePostSearchFilter$SortOrder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof u ? this.a == ((u)object0).a : false;
    }

    public final OcafePostSearchFilter.SortOrder getSortOrder() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "SortOrder(sortOrder=" + this.a + ")";
    }
}


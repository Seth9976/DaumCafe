package net.daum.android.cafe.v5.presentation.screen.otable.search;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public static final int $stable;
    public final OcafePostSearchFilter.SearchRange a;
    public final OcafePostSearchFilter.SortOrder b;

    public i() {
        this(null, null, 3, null);
    }

    public i(OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0, OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafePostSearchFilter$SearchRange0, "searchRange");
        A.checkNotNullParameter(ocafePostSearchFilter$SortOrder0, "sortOrder");
        super();
        this.a = ocafePostSearchFilter$SearchRange0;
        this.b = ocafePostSearchFilter$SortOrder0;
    }

    public i(OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0, OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0, int v, s s0) {
        if((v & 1) != 0) {
            ocafePostSearchFilter$SearchRange0 = OcafePostSearchFilter.SearchRange.TitleAndContent;
        }
        if((v & 2) != 0) {
            ocafePostSearchFilter$SortOrder0 = OcafePostSearchFilter.SortOrder.Latest;
        }
        this(ocafePostSearchFilter$SearchRange0, ocafePostSearchFilter$SortOrder0);
    }

    public final OcafePostSearchFilter.SearchRange component1() {
        return this.a;
    }

    public final OcafePostSearchFilter.SortOrder component2() {
        return this.b;
    }

    public final i copy(OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0, OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafePostSearchFilter$SearchRange0, "searchRange");
        A.checkNotNullParameter(ocafePostSearchFilter$SortOrder0, "sortOrder");
        return new i(ocafePostSearchFilter$SearchRange0, ocafePostSearchFilter$SortOrder0);
    }

    public static i copy$default(i i0, OcafePostSearchFilter.SearchRange ocafePostSearchFilter$SearchRange0, OcafePostSearchFilter.SortOrder ocafePostSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafePostSearchFilter$SearchRange0 = i0.a;
        }
        if((v & 2) != 0) {
            ocafePostSearchFilter$SortOrder0 = i0.b;
        }
        return i0.copy(ocafePostSearchFilter$SearchRange0, ocafePostSearchFilter$SortOrder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return this.a == ((i)object0).a ? this.b == ((i)object0).b : false;
    }

    public final OcafePostSearchFilter.SearchRange getSearchRange() {
        return this.a;
    }

    public final OcafePostSearchFilter.SortOrder getSortOrder() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafePostSearchFilter(searchRange=" + this.a + ", sortOrder=" + this.b + ")";
    }
}


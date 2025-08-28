package net.daum.android.cafe.v5.presentation.screen.otable.search;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public static final int $stable;
    public final OcafeCommentSearchFilter.SortOrder a;

    public f() {
        this(null, 1, null);
    }

    public f(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "sortOrder");
        super();
        this.a = ocafeCommentSearchFilter$SortOrder0;
    }

    public f(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0, int v, s s0) {
        if((v & 1) != 0) {
            ocafeCommentSearchFilter$SortOrder0 = OcafeCommentSearchFilter.SortOrder.Latest;
        }
        this(ocafeCommentSearchFilter$SortOrder0);
    }

    public final OcafeCommentSearchFilter.SortOrder component1() {
        return this.a;
    }

    public final f copy(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "sortOrder");
        return new f(ocafeCommentSearchFilter$SortOrder0);
    }

    public static f copy$default(f f0, OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeCommentSearchFilter$SortOrder0 = f0.a;
        }
        return f0.copy(ocafeCommentSearchFilter$SortOrder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? this.a == ((f)object0).a : false;
    }

    public final OcafeCommentSearchFilter.SortOrder getSortOrder() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeCommentSearchFilter(sortOrder=" + this.a + ")";
    }
}


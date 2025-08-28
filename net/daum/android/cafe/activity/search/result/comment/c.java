package net.daum.android.cafe.activity.search.result.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.X;

public final class c implements X {
    public static final int $stable = 8;
    public OcafeCommentSearchFilter.SortOrder b;

    public c(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "sortOrder");
        super();
        this.b = ocafeCommentSearchFilter$SortOrder0;
    }

    public final OcafeCommentSearchFilter.SortOrder component1() {
        return this.b;
    }

    public final c copy(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "sortOrder");
        return new c(ocafeCommentSearchFilter$SortOrder0);
    }

    public static c copy$default(c c0, OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeCommentSearchFilter$SortOrder0 = c0.b;
        }
        return c0.copy(ocafeCommentSearchFilter$SortOrder0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public Object copyObj() {
        return this.copyObj();
    }

    public c copyObj() {
        return this.copy(this.b);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? this.b == ((c)object0).b : false;
    }

    public final OcafeCommentSearchFilter.SortOrder getSortOrder() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    public final void setSortOrder(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "<set-?>");
        this.b = ocafeCommentSearchFilter$SortOrder0;
    }

    @Override
    public String toString() {
        return "OcafeCommentSearchFilter(sortOrder=" + this.b + ")";
    }
}


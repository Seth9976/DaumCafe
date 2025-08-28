package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OcafeCommentSearchFilter.SortOrder;

public final class e implements f {
    public static final int $stable;
    public final OcafeCommentSearchFilter.SortOrder a;

    public e(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "sortOrder");
        super();
        this.a = ocafeCommentSearchFilter$SortOrder0;
    }

    public final OcafeCommentSearchFilter.SortOrder component1() {
        return this.a;
    }

    public final e copy(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "sortOrder");
        return new e(ocafeCommentSearchFilter$SortOrder0);
    }

    public static e copy$default(e e0, OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeCommentSearchFilter$SortOrder0 = e0.a;
        }
        return e0.copy(ocafeCommentSearchFilter$SortOrder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a : false;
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
        return "SortOrder(sortOrder=" + this.a + ")";
    }
}


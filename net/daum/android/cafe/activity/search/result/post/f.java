package net.daum.android.cafe.activity.search.result.post;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.X;

public final class f implements X {
    public static final int $stable;
    public static final b Companion;
    public IntegratedPostSearchFilter.SearchTarget b;
    public IntegratedPostSearchFilter.SortOrder c;

    static {
        f.Companion = new b(null);
        f.$stable = 8;
    }

    public f(IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0, IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedPostSearchFilter$SearchTarget0, "searchTarget");
        A.checkNotNullParameter(integratedPostSearchFilter$SortOrder0, "sortOrder");
        super();
        this.b = integratedPostSearchFilter$SearchTarget0;
        this.c = integratedPostSearchFilter$SortOrder0;
    }

    public final IntegratedPostSearchFilter.SearchTarget component1() {
        return this.b;
    }

    public final IntegratedPostSearchFilter.SortOrder component2() {
        return this.c;
    }

    public final f copy(IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0, IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedPostSearchFilter$SearchTarget0, "searchTarget");
        A.checkNotNullParameter(integratedPostSearchFilter$SortOrder0, "sortOrder");
        return new f(integratedPostSearchFilter$SearchTarget0, integratedPostSearchFilter$SortOrder0);
    }

    public static f copy$default(f f0, IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0, IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            integratedPostSearchFilter$SearchTarget0 = f0.b;
        }
        if((v & 2) != 0) {
            integratedPostSearchFilter$SortOrder0 = f0.c;
        }
        return f0.copy(integratedPostSearchFilter$SearchTarget0, integratedPostSearchFilter$SortOrder0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public Object copyObj() {
        return this.copyObj();
    }

    public f copyObj() {
        return f.copy$default(this, null, null, 3, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return this.b == ((f)object0).b ? this.c == ((f)object0).c : false;
    }

    public final IntegratedPostSearchFilter.SearchTarget getSearchTarget() {
        return this.b;
    }

    public final IntegratedPostSearchFilter.SortOrder getSortOrder() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.b.hashCode() * 0x1F;
    }

    public final void setSearchTarget(IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0) {
        A.checkNotNullParameter(integratedPostSearchFilter$SearchTarget0, "<set-?>");
        this.b = integratedPostSearchFilter$SearchTarget0;
    }

    public final void setSortOrder(IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedPostSearchFilter$SortOrder0, "<set-?>");
        this.c = integratedPostSearchFilter$SortOrder0;
    }

    @Override
    public String toString() {
        return "IntegratedPostSearchFilter(searchTarget=" + this.b + ", sortOrder=" + this.c + ")";
    }
}


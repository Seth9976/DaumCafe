package net.daum.android.cafe.activity.search.result.name;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.X;

public final class i implements X {
    public static final int $stable;
    public static final f Companion;
    public IntegratedNameSearchFilter.SearchTarget b;
    public IntegratedNameSearchFilter.SortOrder c;

    static {
        i.Companion = new f(null);
        i.$stable = 8;
    }

    public i(IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0, IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SearchTarget0, "searchTarget");
        A.checkNotNullParameter(integratedNameSearchFilter$SortOrder0, "sortOrder");
        super();
        this.b = integratedNameSearchFilter$SearchTarget0;
        this.c = integratedNameSearchFilter$SortOrder0;
    }

    public final IntegratedNameSearchFilter.SearchTarget component1() {
        return this.b;
    }

    public final IntegratedNameSearchFilter.SortOrder component2() {
        return this.c;
    }

    public final i copy(IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0, IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SearchTarget0, "searchTarget");
        A.checkNotNullParameter(integratedNameSearchFilter$SortOrder0, "sortOrder");
        return new i(integratedNameSearchFilter$SearchTarget0, integratedNameSearchFilter$SortOrder0);
    }

    public static i copy$default(i i0, IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0, IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0, int v, Object object0) {
        if((v & 1) != 0) {
            integratedNameSearchFilter$SearchTarget0 = i0.b;
        }
        if((v & 2) != 0) {
            integratedNameSearchFilter$SortOrder0 = i0.c;
        }
        return i0.copy(integratedNameSearchFilter$SearchTarget0, integratedNameSearchFilter$SortOrder0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public Object copyObj() {
        return this.copyObj();
    }

    public i copyObj() {
        return i.copy$default(this, null, null, 3, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return this.b == ((i)object0).b ? this.c == ((i)object0).c : false;
    }

    public final IntegratedNameSearchFilter.SearchTarget getSearchTarget() {
        return this.b;
    }

    public final IntegratedNameSearchFilter.SortOrder getSortOrder() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.b.hashCode() * 0x1F;
    }

    public final void setSearchTarget(IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SearchTarget0, "<set-?>");
        this.b = integratedNameSearchFilter$SearchTarget0;
    }

    public final void setSortOrder(IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SortOrder0, "<set-?>");
        this.c = integratedNameSearchFilter$SortOrder0;
    }

    @Override
    public String toString() {
        return "IntegratedNameSearchFilter(searchTarget=" + this.b + ", sortOrder=" + this.c + ")";
    }
}


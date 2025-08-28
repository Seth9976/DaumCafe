package net.daum.android.cafe.activity.search.result.name;

import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final i create(IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SearchTarget0, "target");
        return new i(integratedNameSearchFilter$SearchTarget0, ((IntegratedNameSearchFilter.SortOrder)s0.first(integratedNameSearchFilter$SearchTarget0.getUsedSortOrders())));
    }
}


package net.daum.android.cafe.activity.search.result.post;

import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final f create(IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0, IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0) {
        Object object0 = null;
        A.checkNotNullParameter(integratedPostSearchFilter$SearchTarget0, "target");
        A.checkNotNullParameter(integratedPostSearchFilter$SortOrder0, "initSortOrder");
        for(Object object1: integratedPostSearchFilter$SearchTarget0.getUsedSortOrders()) {
            if(((IntegratedPostSearchFilter.SortOrder)object1) == integratedPostSearchFilter$SortOrder0) {
                object0 = object1;
                break;
            }
        }
        IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder1 = (IntegratedPostSearchFilter.SortOrder)object0;
        if(integratedPostSearchFilter$SortOrder1 == null) {
            integratedPostSearchFilter$SortOrder1 = (IntegratedPostSearchFilter.SortOrder)s0.first(integratedPostSearchFilter$SearchTarget0.getUsedSortOrders());
        }
        return new f(integratedPostSearchFilter$SearchTarget0, integratedPostSearchFilter$SortOrder1);
    }
}


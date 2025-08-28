package net.daum.android.cafe.activity.search;

import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class o {
    public o(s s0) {
        super();
    }

    public final SearchTarget valueOfOrDefault(String s, SearchTarget searchTarget0) {
        Object object0;
        SearchTarget searchTarget1;
        A.checkNotNullParameter(searchTarget0, "default");
        try {
            if(s == null) {
                searchTarget1 = searchTarget0;
            }
            else {
                searchTarget1 = SearchTarget.valueOf(s);
                if(searchTarget1 == null) {
                    searchTarget1 = searchTarget0;
                }
            }
            object0 = searchTarget1;
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        return !Result.isFailure-impl(object0) ? object0 : searchTarget0;
    }
}


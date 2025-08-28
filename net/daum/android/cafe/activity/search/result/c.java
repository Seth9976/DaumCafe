package net.daum.android.cafe.activity.search.result;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final String getTAG() {
        return SearchResultFragment.p;
    }

    public final void setTAG(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        SearchResultFragment.p = s;
    }
}


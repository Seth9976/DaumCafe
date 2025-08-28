package net.daum.android.cafe.activity.search;

import net.daum.android.cafe.V;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;

public interface h {
    SearchActivityViewModel create(SearchTargetInitParam arg1, String arg2, boolean arg3);

    static SearchActivityViewModel create$default(h h0, SearchTargetInitParam searchTargetInitParam0, String s, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if((v & 4) != 0) {
            z = false;
        }
        return ((V)h0).create(searchTargetInitParam0, s, z);
    }
}


package net.daum.android.cafe.activity.search.result.post;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SearchResultTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class w implements a {
    public w(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchResultTypeModel)a0));
    }

    public SearchResultType from(SearchResultTypeModel searchResultTypeModel0) {
        A.checkNotNullParameter(searchResultTypeModel0, "model");
        switch(v.$EnumSwitchMapping$0[searchResultTypeModel0.ordinal()]) {
            case 1: {
                return SearchResultType.CAFE;
            }
            case 2: {
                return SearchResultType.TABLE;
            }
            case 3: {
                return SearchResultType.ALL;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}


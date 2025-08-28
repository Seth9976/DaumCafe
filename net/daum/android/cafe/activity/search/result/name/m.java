package net.daum.android.cafe.activity.search.result.name;

import java.util.ArrayList;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SearchNameResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedNameModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class m implements a {
    public m(s s0) {
        super();
    }

    public final n empty() {
        return new n(new ArrayList(), 0, 0, false, false, 16, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchNameResultModel)a0));
    }

    public n from(SearchNameResultModel searchNameResultModel0) {
        A.checkNotNullParameter(searchNameResultModel0, "model");
        Iterable iterable0 = searchNameResultModel0.getList();
        B b0 = E.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(b0.from(((SearchedNameModel)object0)));
        }
        return new n(arrayList0, searchNameResultModel0.getPageableCount(), searchNameResultModel0.getTotalCount(), searchNameResultModel0.getHasMore(), true);
    }
}


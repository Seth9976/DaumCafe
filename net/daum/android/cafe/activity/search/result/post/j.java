package net.daum.android.cafe.activity.search.result.post;

import java.util.ArrayList;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SearchPostResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedPostModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class j implements a {
    public j(s s0) {
        super();
    }

    public final k empty() {
        return new k(new ArrayList(), false, 0, 0, "", false, 0x20, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchPostResultModel)a0));
    }

    public k from(SearchPostResultModel searchPostResultModel0) {
        A.checkNotNullParameter(searchPostResultModel0, "model");
        Iterable iterable0 = searchPostResultModel0.getList();
        B b0 = E.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(b0.from(((SearchedPostModel)object0)));
        }
        return new k(s0.toMutableList(arrayList0), searchPostResultModel0.isMore(), searchPostResultModel0.getPageableCount(), searchPostResultModel0.getTotalCount(), searchPostResultModel0.getSearchCtx(), true);
    }
}


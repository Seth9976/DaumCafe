package net.daum.android.cafe.v5.presentation.screen.otable.search;

import java.util.ArrayList;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.result.post.x;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.v5.domain.model.SearchCommentResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedCommentModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class j0 implements a {
    public j0(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchCommentResultModel)a0));
    }

    public k0 from(SearchCommentResultModel searchCommentResultModel0) {
        A.checkNotNullParameter(searchCommentResultModel0, "model");
        k0 k00 = new k0();
        Iterable iterable0 = searchCommentResultModel0.getList();
        x x0 = y.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(x0.from(((SearchedCommentModel)object0)));
        }
        k00.addAll(arrayList0);
        k00.setHasMore(searchCommentResultModel0.isMore());
        k00.setTotalCount(searchCommentResultModel0.getTotalCount());
        return k00;
    }
}


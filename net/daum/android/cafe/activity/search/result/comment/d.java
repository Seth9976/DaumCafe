package net.daum.android.cafe.activity.search.result.comment;

import java.util.ArrayList;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.result.post.x;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.v5.domain.model.SearchCommentResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedCommentModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class d implements a {
    public d(s s0) {
        super();
    }

    public final e empty() {
        return new e(new ArrayList(), false, 0, 0, false, 16, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchCommentResultModel)a0));
    }

    public e from(SearchCommentResultModel searchCommentResultModel0) {
        A.checkNotNullParameter(searchCommentResultModel0, "model");
        Iterable iterable0 = searchCommentResultModel0.getList();
        x x0 = y.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(x0.from(((SearchedCommentModel)object0)));
        }
        return new e(arrayList0, searchCommentResultModel0.isMore(), searchCommentResultModel0.getPageableCount(), searchCommentResultModel0.getTotalCount(), true);
    }
}


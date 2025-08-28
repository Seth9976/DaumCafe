package net.daum.android.cafe.v5.presentation.screen.otable.search;

import java.util.ArrayList;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.result.post.C;
import net.daum.android.cafe.activity.search.result.post.D;
import net.daum.android.cafe.v5.domain.model.SearchPostResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedPostModel.TablePost;
import net.daum.android.cafe.v5.presentation.base.a;

public final class l0 implements a {
    public l0(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchPostResultModel)a0));
    }

    public m0 from(SearchPostResultModel searchPostResultModel0) {
        A.checkNotNullParameter(searchPostResultModel0, "model");
        m0 m00 = new m0();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: searchPostResultModel0.getList()) {
            if(object0 instanceof TablePost) {
                arrayList0.add(object0);
            }
        }
        C c0 = D.Companion;
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(c0.from(((TablePost)object1)));
        }
        m00.addAll(arrayList1);
        m00.setHasMore(searchPostResultModel0.isMore());
        m00.setTotalCount(searchPostResultModel0.getTotalCount());
        return m00;
    }
}


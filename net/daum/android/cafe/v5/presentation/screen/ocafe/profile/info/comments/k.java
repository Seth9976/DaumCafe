package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UserCommentModel;
import net.daum.android.cafe.v5.domain.model.UserCommentsModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class k implements a {
    public k(s s0) {
        super();
    }

    public final l empty() {
        return new l(h0.emptyList(), false);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((UserCommentsModel)a0));
    }

    public l from(UserCommentsModel userCommentsModel0) {
        A.checkNotNullParameter(userCommentsModel0, "model");
        Iterable iterable0 = userCommentsModel0.getUserComments();
        d d0 = e.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(d0.from(((UserCommentModel)object0)));
        }
        return new l(arrayList0, userCommentsModel0.getHasMore());
    }
}


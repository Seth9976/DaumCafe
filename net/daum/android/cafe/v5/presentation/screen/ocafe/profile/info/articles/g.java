package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UserPostModel;
import net.daum.android.cafe.v5.domain.model.UserPostsModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class g implements a {
    public g(s s0) {
        super();
    }

    public final h empty() {
        return new h(h0.emptyList(), false);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((UserPostsModel)a0));
    }

    public h from(UserPostsModel userPostsModel0) {
        A.checkNotNullParameter(userPostsModel0, "model");
        Iterable iterable0 = userPostsModel0.getUserPosts();
        b b0 = c.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(b0.from(((UserPostModel)object0)));
        }
        return new h(arrayList0, userPostsModel0.getHasMore());
    }
}


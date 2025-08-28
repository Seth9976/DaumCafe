package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UserPostModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.screen.otable.post.H0;

public final class b implements a {
    public b(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((UserPostModel)a0));
    }

    public c from(UserPostModel userPostModel0) {
        A.checkNotNullParameter(userPostModel0, "model");
        return new c(e.Companion.from(userPostModel0.getPost()), new OcafeImage(userPostModel0.getContentSummary().representationImage()), H0.Companion.from(userPostModel0.getTable()));
    }
}


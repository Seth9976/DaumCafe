package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UserCommentModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.screen.otable.post.H0;

public final class d implements a {
    public d(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((UserCommentModel)a0));
    }

    public e from(UserCommentModel userCommentModel0) {
        A.checkNotNullParameter(userCommentModel0, "model");
        return new e(g.Companion.from(userCommentModel0.getComment()), net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e.Companion.from(userCommentModel0.getPost()), H0.Companion.from(userCommentModel0.getTable()));
    }
}


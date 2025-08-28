package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.PostDetailModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class d implements a {
    public d(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((PostDetailModel)a0));
    }

    public e from(PostDetailModel postDetailModel0) {
        A.checkNotNullParameter(postDetailModel0, "model");
        return new e(postDetailModel0.getPostId(), postDetailModel0.getTitle(), postDetailModel0.getCommentCount(), postDetailModel0.getRecommendCount(), postDetailModel0.isCloseComment(), PostStatus.Companion.from(postDetailModel0.getStatus()), postDetailModel0.getCreatedAt(), postDetailModel0.isNew());
    }
}


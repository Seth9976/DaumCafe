package net.daum.android.cafe.activity.search.result.post;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SearchedCommentModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

public final class x implements a {
    public x(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((SearchedCommentModel)a0));
    }

    public y from(SearchedCommentModel searchedCommentModel0) {
        A.checkNotNullParameter(searchedCommentModel0, "model");
        return new y(searchedCommentModel0.getCommentId(), searchedCommentModel0.getPostId(), searchedCommentModel0.getTableId(), searchedCommentModel0.getTableName(), searchedCommentModel0.getTitle(), searchedCommentModel0.getContent(), searchedCommentModel0.getUrl(), new OcafeImage(searchedCommentModel0.getImageUrl()), searchedCommentModel0.getEmoticonUrl(), searchedCommentModel0.getPostUrl(), searchedCommentModel0.getNickname(), searchedCommentModel0.getRecommendCount(), searchedCommentModel0.getCreatedAt(), searchedCommentModel0.getUpdatedAt(), searchedCommentModel0.isNew());
    }
}


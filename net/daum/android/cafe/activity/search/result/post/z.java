package net.daum.android.cafe.activity.search.result.post;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SearchedPostModel.CafeArticle;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

public final class z implements a {
    public z(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((CafeArticle)a0));
    }

    public A from(CafeArticle searchedPostModel$CafeArticle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(searchedPostModel$CafeArticle0, "model");
        return new A(searchedPostModel$CafeArticle0.getId(), searchedPostModel$CafeArticle0.getTitle(), searchedPostModel$CafeArticle0.getNickname(), searchedPostModel$CafeArticle0.getDescription(), searchedPostModel$CafeArticle0.getLink(), searchedPostModel$CafeArticle0.getCafeName(), searchedPostModel$CafeArticle0.getCafeUrl(), new OcafeImage(searchedPostModel$CafeArticle0.getThumbnailUrl()), searchedPostModel$CafeArticle0.getPubDate(), searchedPostModel$CafeArticle0.getCommentCount(), searchedPostModel$CafeArticle0.getGrpCode(), searchedPostModel$CafeArticle0.getFldId(), searchedPostModel$CafeArticle0.getDataId(), SearchResultType.Companion.from(searchedPostModel$CafeArticle0.getType()), searchedPostModel$CafeArticle0.isNew(), searchedPostModel$CafeArticle0.isSearchOpen());
    }
}


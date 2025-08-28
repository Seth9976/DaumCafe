package net.daum.android.cafe.activity.search.result.post;

import Dc.i;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.CommentsInTable;
import net.daum.android.cafe.v5.data.repository.K;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class h extends BaseUseCase {
    public static final int $stable = 8;
    public final i a;

    public h(i i0) {
        A.checkNotNullParameter(i0, "searchRepository");
        super();
        this.a = i0;
    }

    public final kotlinx.coroutines.flow.h invoke(CommentsInTable searchRequestDTO$CommentsInTable0) {
        A.checkNotNullParameter(searchRequestDTO$CommentsInTable0, "request");
        return BaseUseCase.toAsyncState$default(this, ((K)this.a).getOtableCommentSearchResult(searchRequestDTO$CommentsInTable0), false, 1, null);
    }
}


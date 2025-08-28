package net.daum.android.cafe.activity.search.result.post;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.PostsInTable;
import net.daum.android.cafe.v5.data.repository.K;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class i extends BaseUseCase {
    public static final int $stable = 8;
    public final Dc.i a;

    public i(Dc.i i0) {
        A.checkNotNullParameter(i0, "repository");
        super();
        this.a = i0;
    }

    public final Dc.i getRepository() {
        return this.a;
    }

    public final h invoke(PostsInTable searchRequestDTO$PostsInTable0) {
        A.checkNotNullParameter(searchRequestDTO$PostsInTable0, "request");
        return BaseUseCase.toAsyncState$default(this, ((K)this.a).getOtablePostSearchResult(searchRequestDTO$PostsInTable0), false, 1, null);
    }
}


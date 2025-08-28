package net.daum.android.cafe.activity.search.result.comment;

import G9.a;
import Hb.C;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.Comments;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class n extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final C b;

    public n(CafeApiCoroutineConverter cafeApiCoroutineConverter0, C c0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(c0, "searchApi");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = c0;
    }

    public final CafeApiCoroutineConverter getConverter() {
        return this.a;
    }

    public final C getSearchApi() {
        return this.b;
    }

    public final h invoke(Comments searchRequestDTO$Comments0) {
        A.checkNotNullParameter(searchRequestDTO$Comments0, "request");
        a a0 = new a(4, this, searchRequestDTO$Comments0);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(a0), false, 1, null);
    }
}


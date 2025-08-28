package Gc;

import Y8.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class c extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final a b;

    public c(CafeApiCoroutineConverter cafeApiCoroutineConverter0, a a0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(a0, "repository");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = a0;
    }

    public final h invoke(ArticleMeta articleMeta0, boolean z) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        b b0 = new b(this, articleMeta0, z);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(b0), false, 1, null);
    }
}


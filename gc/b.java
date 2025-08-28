package Gc;

import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.v5.domain.usecase.compat.d;
import v7.N;

public final class b implements d {
    public final c a;
    public final ArticleMeta b;
    public final boolean c;

    public b(c c0, ArticleMeta articleMeta0, boolean z) {
        super();
        this.a = c0;
        this.b = articleMeta0;
        this.c = z;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        return this.a.b.getArticle(this.b, this.c);
    }
}


package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class f extends p {
    public static final int $stable = 8;
    public final Article a;

    public f(Article article0) {
        A.checkNotNullParameter(article0, "article");
        super(null);
        this.a = article0;
    }

    public final Article getArticle() {
        return this.a;
    }
}


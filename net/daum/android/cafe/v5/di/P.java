package net.daum.android.cafe.v5.di;

import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryDB;

public final class p implements b {
    public final e a;

    public p(e e0) {
        super();
        this.a = e0;
    }

    public static p create(e e0) {
        return new p(e0);
    }

    public Kb.b get() {
        return p.provideArticleHistoryDao(((ArticleHistoryDB)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static Kb.b provideArticleHistoryDao(ArticleHistoryDB articleHistoryDB0) {
        return (Kb.b)d.checkNotNullFromProvides(o.INSTANCE.provideArticleHistoryDao(articleHistoryDB0));
    }
}


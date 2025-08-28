package net.daum.android.cafe.v5.di;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryDB;

public final class t0 implements b {
    public final e a;

    public t0(e e0) {
        super();
        this.a = e0;
    }

    public static t0 create(e e0) {
        return new t0(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public ArticleHistoryDB get() {
        return t0.providesArticleHistoryDatabase(((Context)this.a.get()));
    }

    public static ArticleHistoryDB providesArticleHistoryDatabase(Context context0) {
        return (ArticleHistoryDB)d.checkNotNullFromProvides(s0.INSTANCE.providesArticleHistoryDatabase(context0));
    }
}


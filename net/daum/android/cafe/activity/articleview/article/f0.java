package net.daum.android.cafe.activity.articleview.article;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class f0 implements g0 {
    public static final int $stable = 8;
    public final Article a;

    public f0(Article article0) {
        A.checkNotNullParameter(article0, "article");
        super();
        this.a = article0;
    }

    public final Article component1() {
        return this.a;
    }

    public final f0 copy(Article article0) {
        A.checkNotNullParameter(article0, "article");
        return new f0(article0);
    }

    public static f0 copy$default(f0 f00, Article article0, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = f00.a;
        }
        return f00.copy(article0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f0 ? A.areEqual(this.a, ((f0)object0).a) : false;
    }

    public final Article getArticle() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "VisitCafe(article=" + this.a + ")";
    }
}


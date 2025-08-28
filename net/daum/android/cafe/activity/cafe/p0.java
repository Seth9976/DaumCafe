package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class p0 extends A0 {
    public static final int $stable = 8;
    public final Article a;

    public p0(Article article0) {
        A.checkNotNullParameter(article0, "article");
        super(null);
        this.a = article0;
    }

    public final Article component1() {
        return this.a;
    }

    public final p0 copy(Article article0) {
        A.checkNotNullParameter(article0, "article");
        return new p0(article0);
    }

    public static p0 copy$default(p0 p00, Article article0, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = p00.a;
        }
        return p00.copy(article0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p0 ? A.areEqual(this.a, ((p0)object0).a) : false;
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
        return "GoComment(article=" + this.a + ")";
    }
}


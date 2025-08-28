package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class i0 extends A0 {
    public static final int $stable = 8;
    public final Article a;

    public i0(Article article0) {
        A.checkNotNullParameter(article0, "article");
        super(null);
        this.a = article0;
    }

    public final Article component1() {
        return this.a;
    }

    public final i0 copy(Article article0) {
        A.checkNotNullParameter(article0, "article");
        return new i0(article0);
    }

    public static i0 copy$default(i0 i00, Article article0, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = i00.a;
        }
        return i00.copy(article0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i0 ? A.areEqual(this.a, ((i0)object0).a) : false;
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
        return "GoArticle(article=" + this.a + ")";
    }
}


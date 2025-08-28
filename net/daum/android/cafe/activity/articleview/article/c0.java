package net.daum.android.cafe.activity.articleview.article;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class c0 implements g0 {
    public static final int $stable = 8;
    public final Article a;
    public final boolean b;

    public c0(Article article0, boolean z) {
        A.checkNotNullParameter(article0, "article");
        super();
        this.a = article0;
        this.b = z;
    }

    public final Article component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final c0 copy(Article article0, boolean z) {
        A.checkNotNullParameter(article0, "article");
        return new c0(article0, z);
    }

    public static c0 copy$default(c0 c00, Article article0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = c00.a;
        }
        if((v & 2) != 0) {
            z = c00.b;
        }
        return c00.copy(article0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c0)) {
            return false;
        }
        return A.areEqual(this.a, ((c0)object0).a) ? this.b == ((c0)object0).b : false;
    }

    public final Article getArticle() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    public final boolean isBookmarked() {
        return this.b;
    }

    @Override
    public String toString() {
        return "ToggleBookmark(article=" + this.a + ", isBookmarked=" + this.b + ")";
    }
}


package qb;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.z;

public final class e extends h {
    public static final int $stable = 8;
    public final Article b;
    public final String c;

    public e(Article article0) {
        A.checkNotNullParameter(article0, "article");
        super(article0, null);
        this.b = article0;
        this.c = "opensearch";
    }

    public final Article component1() {
        return this.b;
    }

    public final e copy(Article article0) {
        A.checkNotNullParameter(article0, "article");
        return new e(article0);
    }

    public static e copy$default(e e0, Article article0, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = e0.b;
        }
        return e0.copy(article0);
    }

    @Override  // qb.h
    public String createPermalink() {
        String s = z.createPermalink(this.getArticle());
        A.checkNotNullExpressionValue(s, "createPermalink(...)");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    @Override  // qb.h
    public String getAction() {
        return this.c;
    }

    @Override  // qb.h
    public Article getArticle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return "Normal(article=" + this.b + ")";
    }
}


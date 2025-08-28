package qb;

import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.z;

public final class b extends h {
    public static final int $stable = 8;
    public final Article b;
    public final String c;
    public final String d;

    public b(Article article0, String s) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "categoryId");
        super(article0, null);
        this.b = article0;
        this.c = s;
        this.d = "cafefavoritearticle";
    }

    public final Article component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final b copy(Article article0, String s) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "categoryId");
        return new b(article0, s);
    }

    public static b copy$default(b b0, Article article0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = b0.b;
        }
        if((v & 2) != 0) {
            s = b0.c;
        }
        return b0.copy(article0, s);
    }

    @Override  // qb.h
    public String createPermalink() {
        String s = z.createPermalink(this.getArticle(), "cafefavoritearticle");
        A.checkNotNullExpressionValue(s, "createPermalink(...)");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return A.areEqual(this.b, ((b)object0).b) ? A.areEqual(this.c, ((b)object0).c) : false;
    }

    @Override  // qb.h
    public String getAction() {
        return this.d;
    }

    @Override  // qb.h
    public Article getArticle() {
        return this.b;
    }

    public final String getCategoryId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.b.hashCode() * 0x1F;
    }

    @Override  // qb.h
    public Map schemeParams() {
        return G0.plus(this.a(), F0.mapOf(t.to("categoryid", this.c)));
    }

    @Override
    public String toString() {
        return "CafeFavoriteArticle(article=" + this.b + ", categoryId=" + this.c + ")";
    }
}


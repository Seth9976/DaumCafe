package qb;

import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.z;

public final class f extends h {
    public static final int $stable = 8;
    public final Article b;
    public final String c;

    public f(Article article0) {
        A.checkNotNullParameter(article0, "article");
        super(article0, null);
        this.b = article0;
        this.c = "opensearch";
    }

    public final Article component1() {
        return this.b;
    }

    public final f copy(Article article0) {
        A.checkNotNullParameter(article0, "article");
        return new f(article0);
    }

    public static f copy$default(f f0, Article article0, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = f0.b;
        }
        return f0.copy(article0);
    }

    @Override  // qb.h
    public String createPermalink() {
        String s = z.createPermalink(this.getArticle());
        String s1 = this.getArticle().getSearchCtx();
        if(s1 == null) {
            s1 = "";
        }
        return s + "&searchCtx=" + s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.b, ((f)object0).b) : false;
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

    @Override  // qb.h
    public Map schemeParams() {
        Map map0 = this.a();
        String s = this.getArticle().getSearchCtx();
        if(s == null) {
            s = "";
        }
        return G0.plus(map0, F0.mapOf(t.to("searchCtx", s)));
    }

    @Override
    public String toString() {
        return "OpenSearch(article=" + this.b + ")";
    }
}


package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Article;

public final class q {
    public static final int $stable = 8;
    public final ArticleUpdateEventType a;
    public final Article b;
    public final Article c;

    public q(ArticleUpdateEventType articleUpdateEventType0, Article article0, Article article1) {
        A.checkNotNullParameter(articleUpdateEventType0, "type");
        A.checkNotNullParameter(article0, "originArticle");
        super();
        this.a = articleUpdateEventType0;
        this.b = article0;
        this.c = article1;
    }

    public q(ArticleUpdateEventType articleUpdateEventType0, Article article0, Article article1, int v, s s0) {
        if((v & 4) != 0) {
            article1 = null;
        }
        this(articleUpdateEventType0, article0, article1);
    }

    public final ArticleUpdateEventType component1() {
        return this.a;
    }

    public final Article component2() {
        return this.b;
    }

    public final Article component3() {
        return this.c;
    }

    public final q copy(ArticleUpdateEventType articleUpdateEventType0, Article article0, Article article1) {
        A.checkNotNullParameter(articleUpdateEventType0, "type");
        A.checkNotNullParameter(article0, "originArticle");
        return new q(articleUpdateEventType0, article0, article1);
    }

    public static q copy$default(q q0, ArticleUpdateEventType articleUpdateEventType0, Article article0, Article article1, int v, Object object0) {
        if((v & 1) != 0) {
            articleUpdateEventType0 = q0.a;
        }
        if((v & 2) != 0) {
            article0 = q0.b;
        }
        if((v & 4) != 0) {
            article1 = q0.c;
        }
        return q0.copy(articleUpdateEventType0, article0, article1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        if(this.a != ((q)object0).a) {
            return false;
        }
        return A.areEqual(this.b, ((q)object0).b) ? A.areEqual(this.c, ((q)object0).c) : false;
    }

    public final Article getNewArticle() {
        return this.c;
    }

    public final Article getOriginArticle() {
        return this.b;
    }

    public final ArticleUpdateEventType getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        return this.c == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + this.c.hashCode();
    }

    @Override
    public String toString() {
        return "ArticleUpdateEvent(type=" + this.a + ", originArticle=" + this.b + ", newArticle=" + this.c + ")";
    }
}


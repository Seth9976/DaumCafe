package net.daum.android.cafe.activity.articleview.article;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class b0 implements g0 {
    public static final int $stable = 8;
    public final ArticleMeta a;
    public final ArticleViewType b;
    public final Article c;

    public b0(ArticleMeta articleMeta0, ArticleViewType articleViewType0, Article article0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(article0, "article");
        super();
        this.a = articleMeta0;
        this.b = articleViewType0;
        this.c = article0;
    }

    public final ArticleMeta component1() {
        return this.a;
    }

    public final ArticleViewType component2() {
        return this.b;
    }

    public final Article component3() {
        return this.c;
    }

    public final b0 copy(ArticleMeta articleMeta0, ArticleViewType articleViewType0, Article article0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(article0, "article");
        return new b0(articleMeta0, articleViewType0, article0);
    }

    public static b0 copy$default(b0 b00, ArticleMeta articleMeta0, ArticleViewType articleViewType0, Article article0, int v, Object object0) {
        if((v & 1) != 0) {
            articleMeta0 = b00.a;
        }
        if((v & 2) != 0) {
            articleViewType0 = b00.b;
        }
        if((v & 4) != 0) {
            article0 = b00.c;
        }
        return b00.copy(articleMeta0, articleViewType0, article0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((b0)object0).a)) {
            return false;
        }
        return this.b == ((b0)object0).b ? A.areEqual(this.c, ((b0)object0).c) : false;
    }

    public final Article getArticle() {
        return this.c;
    }

    public final ArticleMeta getArticleMeta() {
        return this.a;
    }

    public final ArticleViewType getViewType() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "ShowShareDialog(articleMeta=" + this.a + ", viewType=" + this.b + ", article=" + this.c + ")";
    }
}


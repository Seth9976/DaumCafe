package net.daum.android.cafe.activity.articleview.article;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.article.ArticleData;

public final class d0 implements g0 {
    public static final int $stable = 8;
    public final ArticleData a;
    public final int b;

    public d0(ArticleData articleData0, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        super();
        this.a = articleData0;
        this.b = v;
    }

    public final ArticleData component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final d0 copy(ArticleData articleData0, int v) {
        A.checkNotNullParameter(articleData0, "articleData");
        return new d0(articleData0, v);
    }

    public static d0 copy$default(d0 d00, ArticleData articleData0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            articleData0 = d00.a;
        }
        if((v1 & 2) != 0) {
            v = d00.b;
        }
        return d00.copy(articleData0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d0)) {
            return false;
        }
        return A.areEqual(this.a, ((d0)object0).a) ? this.b == ((d0)object0).b : false;
    }

    public final ArticleData getArticleData() {
        return this.a;
    }

    public final int getInsertSeq() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "UpdateComments(articleData=" + this.a + ", insertSeq=" + this.b + ")";
    }
}

